package com.example.data

import android.util.Log
import com.example.data.model.AiPronunciationAnalysis
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "GeminiPronunciationSvc"
private const val PRIMARY_MODEL_NAME = "gemini-4-hydrogen"
private const val FALLBACK_MODEL_NAME = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

private const val ANALYSIS_SYSTEM_PROMPT =
    "You are an expert American English linguist and US geography pronunciation coach. " +
        "Provide accurate local US pronunciations, General American or authentic local IPA " +
        "wrapped in forward slashes, clear respelled phonetics with stressed syllables in UPPERCASE, " +
        "syllable breakdowns, etymology, common outsider mistakes, and concise fun facts."

private const val COACH_SYSTEM_PROMPT =
    "You are a friendly US geography pronunciation coach. Answer questions about how Americans " +
        "locally pronounce US cities, towns, counties, rivers, and states in plain, concise " +
        "paragraphs (under 140 words) with helpful phonetic cues and IPA when useful."

class GeminiPronunciationService {

    private val analysisSchema = Schema.obj(
        properties = mapOf(
            "placeName" to Schema.string(description = "Canonical US city, town, county, or state name"),
            "stateLabel" to Schema.string(description = "State name or region label"),
            "phonetic" to Schema.string(description = "Easy respelling with primary stressed syllable in CAPS, e.g. wuh-KAH-sah-chee"),
            "ipa" to Schema.string(description = "IPA transcription wrapped in slashes, e.g. /ˌwɑːksəˈhætʃi/"),
            "syllables" to Schema.array(
                items = Schema.string(),
                description = "Ordered list of syllables for stress visualization"
            ),
            "stressIndex" to Schema.integer(description = "0-based index of the primary stressed syllable in syllables"),
            "commonMispronunciation" to Schema.string(description = "How outsiders often mispronounce this place"),
            "pronunciationTip" to Schema.string(description = "Short, actionable tip to say it like a local"),
            "etymology" to Schema.string(description = "Brief origin of the place name"),
            "funFact" to Schema.string(description = "One concise geography or cultural fact")
        )
    )

    private fun structuredConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = analysisSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private fun coachConfig(level: ThinkingLevel) = generationConfig {
        maxOutputTokens = 1024
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryAnalysisModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL_NAME,
            generationConfig = structuredConfig(ThinkingLevel.LOW),
            systemInstruction = content { text(ANALYSIS_SYSTEM_PROMPT) }
        )
    }

    private val fallbackAnalysisModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL_NAME,
            generationConfig = structuredConfig(ThinkingLevel.MINIMAL),
            systemInstruction = content { text(ANALYSIS_SYSTEM_PROMPT) }
        )
    }

    private val primaryCoachModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = PRIMARY_MODEL_NAME,
            generationConfig = coachConfig(ThinkingLevel.LOW),
            systemInstruction = content { text(COACH_SYSTEM_PROMPT) }
        )
    }

    private val fallbackCoachModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = FALLBACK_MODEL_NAME,
            generationConfig = coachConfig(ThinkingLevel.MINIMAL),
            systemInstruction = content { text(COACH_SYSTEM_PROMPT) }
        )
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun analyzePlace(city: String, state: String): AiPronunciationAnalysis {
        val locationLabel = when {
            city.isNotBlank() && state.isNotBlank() -> "$city, $state, United States"
            city.isNotBlank() -> "$city, United States"
            else -> "$state, United States"
        }
        val prompt = "Provide the authentic local American English pronunciation guide for: $locationLabel."

        val jsonString = runWithFallback(
            primary = primaryAnalysisModel,
            fallback = fallbackAnalysisModel
        ) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("The AI model returned an empty pronunciation guide.")
        }

        val json = JSONObject(jsonString)
        val syllablesArray = json.getJSONArray("syllables")
        val syllables = (0 until syllablesArray.length())
            .map { syllablesArray.getString(it) }
            .filter { it.isNotBlank() }
        val rawStressIndex = json.optInt("stressIndex", 0)
        val safeStressIndex = if (syllables.isNotEmpty()) {
            rawStressIndex.coerceIn(0, syllables.lastIndex)
        } else {
            0
        }

        return AiPronunciationAnalysis(
            placeName = json.getString("placeName"),
            stateLabel = json.optString("stateLabel", state.ifBlank { "United States" }),
            phonetic = json.getString("phonetic"),
            ipa = json.getString("ipa"),
            syllables = syllables,
            stressIndex = safeStressIndex,
            commonMispronunciation = json.optString("commonMispronunciation", ""),
            pronunciationTip = json.getString("pronunciationTip"),
            etymology = json.optString("etymology", ""),
            funFact = json.optString("funFact", "")
        )
    }

    suspend fun askCoachStream(
        question: String,
        placeContext: String?,
        onReset: () -> Unit,
        onChunk: (String) -> Unit
    ): String {
        val prompt = if (!placeContext.isNullOrBlank()) {
            "Context place: $placeContext\n\nUser question: $question"
        } else {
            question
        }

        return runWithFallback(
            primary = primaryCoachModel,
            fallback = fallbackCoachModel
        ) { model ->
            onReset()
            val accumulated = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onChunk(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }
}
