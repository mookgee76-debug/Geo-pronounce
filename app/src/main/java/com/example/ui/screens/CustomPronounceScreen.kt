package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AiAnalysisUiState
import com.example.ui.AiPronunciationViewModel
import com.example.ui.PronunciationViewModel
import com.example.ui.components.AiCoachSection
import com.example.ui.components.AiPronunciationResultSection
import com.example.ui.theme.AccentGreen
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CustomPronounceScreen(
    viewModel: PronunciationViewModel,
    aiViewModel: AiPronunciationViewModel,
    modifier: Modifier = Modifier
) {
    val cityInput by viewModel.customCityInput.collectAsState()
    val stateInput by viewModel.customStateInput.collectAsState()
    val speechRate by viewModel.customSpeechRate.collectAsState()
    val pitch by viewModel.customPitch.collectAsState()
    val isSpeaking by viewModel.ttsEngine.isSpeaking.collectAsState()
    val analysisState by aiViewModel.analysisState.collectAsState()
    val coachState by aiViewModel.coachState.collectAsState()
    val coachQuestion by aiViewModel.coachQuestion.collectAsState()

    val quickSuggestions = listOf(
        "Kalamazoo" to "Michigan",
        "Walla Walla" to "Washington",
        "Waxahachie" to "Texas",
        "Oshkosh" to "Wisconsin",
        "Ephrata" to "Pennsylvania",
        "Scituate" to "Massachusetts",
        "Buda" to "Texas",
        "Cuyahoga" to "Ohio"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .testTag("custom_pronounce_screen")
    ) {
        // Banner
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.RecordVoiceOver,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text = "Pronounce Any US City or Town",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Type any town, county, or state to hear clear US English speech synthesis with adjustable pitch and speed.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Input Fields
        OutlinedTextField(
            value = cityInput,
            onValueChange = { viewModel.setCustomCity(it) },
            label = { Text("City or Town Name") },
            placeholder = { Text("e.g. Walla Walla, Schenectady") },
            trailingIcon = {
                if (cityInput.isNotEmpty()) {
                    IconButton(onClick = { viewModel.setCustomCity("") }) {
                        Icon(Icons.Filled.Clear, contentDescription = "Clear")
                    }
                }
            },
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("custom_city_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = stateInput,
            onValueChange = { viewModel.setCustomState(it) },
            label = { Text("State Name or Abbreviation (Optional)") },
            placeholder = { Text("e.g. Washington, WA, New York") },
            trailingIcon = {
                if (stateInput.isNotEmpty()) {
                    IconButton(onClick = { viewModel.setCustomState("") }) {
                        Icon(Icons.Filled.Clear, contentDescription = "Clear")
                    }
                }
            },
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("custom_state_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Quick Suggestions
        Text(
            text = "Try Notable Fun US Place Names:",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(8.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            quickSuggestions.forEach { (city, state) ->
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.clickable {
                        viewModel.setCustomCity(city)
                        viewModel.setCustomState(state)
                        viewModel.playAudio("$city, $state", rateOverride = speechRate)
                    }
                ) {
                    Text(
                        text = "$city, $state",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Audio Tuning Controls
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Tune,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Voice Synthesis Controls",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Speed Slider
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Speech Rate:",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold)
                    )
                    Text(
                        text = "${((speechRate * 100).roundToInt()) / 100f}x",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Slider(
                    value = speechRate,
                    onValueChange = { viewModel.setCustomSpeechRate(it) },
                    valueRange = 0.4f..1.5f,
                    colors = SliderDefaults.colors(
                        thumbColor = MaterialTheme.colorScheme.primary,
                        activeTrackColor = MaterialTheme.colorScheme.primary
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Pitch Slider
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Voice Pitch:",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold)
                    )
                    Text(
                        text = "${((pitch * 100).roundToInt()) / 100f}x",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Slider(
                    value = pitch,
                    onValueChange = { viewModel.setCustomPitch(it) },
                    valueRange = 0.6f..1.4f,
                    colors = SliderDefaults.colors(
                        thumbColor = MaterialTheme.colorScheme.secondary,
                        activeTrackColor = MaterialTheme.colorScheme.secondary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Big Pronounce Button
        Button(
            onClick = { viewModel.playCustomAudio() },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("custom_pronounce_btn"),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isSpeaking) AccentGreen else MaterialTheme.colorScheme.primary
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = if (isSpeaking) "Speaking Place..." else "Pronounce Place",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Gemini AI Breakdown Button
        FilledTonalButton(
            onClick = { aiViewModel.analyzePlace(cityInput, stateInput) },
            enabled = analysisState !is AiAnalysisUiState.Loading,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("ai_analyze_btn"),
            shape = RoundedCornerShape(16.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.AutoAwesome,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (analysisState is AiAnalysisUiState.Loading) {
                    "Analyzing with Gemini AI..."
                } else {
                    "Analyze with Gemini AI"
                },
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // AI Analysis Result Card
        AiPronunciationResultSection(
            state = analysisState,
            onRetry = { aiViewModel.analyzePlace(cityInput, stateInput) },
            onPlayAnalysisAudio = { analysis ->
                viewModel.playAudio(
                    "${analysis.placeName}, ${analysis.stateLabel}",
                    rateOverride = speechRate
                )
            },
            onPlaySlowAudio = { analysis ->
                viewModel.playSlowAudio("${analysis.placeName}, ${analysis.stateLabel}")
            }
        )

        if (analysisState !is AiAnalysisUiState.Idle) {
            Spacer(modifier = Modifier.height(18.dp))
        }

        // Streaming AI Pronunciation Coach
        AiCoachSection(
            questionInput = coachQuestion,
            coachState = coachState,
            onQuestionChange = { aiViewModel.setCoachQuestion(it) },
            onAskCoach = { aiViewModel.askCoach(cityInput, stateInput) }
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}
