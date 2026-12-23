package com.example.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class UserProgressManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("geo_pronounce_prefs", Context.MODE_PRIVATE)

    private val _bookmarkedIds = MutableStateFlow<Set<String>>(emptySet())
    val bookmarkedIds: StateFlow<Set<String>> = _bookmarkedIds.asStateFlow()

    private val _masteredFlashcardIds = MutableStateFlow<Set<String>>(emptySet())
    val masteredFlashcardIds: StateFlow<Set<String>> = _masteredFlashcardIds.asStateFlow()

    private val _quizScore = MutableStateFlow(0)
    val quizScore: StateFlow<Int> = _quizScore.asStateFlow()

    private val _totalQuizAnswered = MutableStateFlow(0)
    val totalQuizAnswered: StateFlow<Int> = _totalQuizAnswered.asStateFlow()

    init {
        val savedBookmarks = prefs.getStringSet(KEY_BOOKMARKS, emptySet()) ?: emptySet()
        _bookmarkedIds.value = savedBookmarks

        val savedMastered = prefs.getStringSet(KEY_MASTERED, emptySet()) ?: emptySet()
        _masteredFlashcardIds.value = savedMastered

        _quizScore.value = prefs.getInt(KEY_QUIZ_SCORE, 0)
        _totalQuizAnswered.value = prefs.getInt(KEY_QUIZ_TOTAL, 0)
    }

    fun toggleBookmark(id: String) {
        val current = _bookmarkedIds.value.toMutableSet()
        if (current.contains(id)) {
            current.remove(id)
        } else {
            current.add(id)
        }
        _bookmarkedIds.value = current
        prefs.edit().putStringSet(KEY_BOOKMARKS, current).apply()
    }

    fun isBookmarked(id: String): Boolean {
        return _bookmarkedIds.value.contains(id)
    }

    fun markFlashcardMastered(id: String, mastered: Boolean) {
        val current = _masteredFlashcardIds.value.toMutableSet()
        if (mastered) {
            current.add(id)
        } else {
            current.remove(id)
        }
        _masteredFlashcardIds.value = current
        prefs.edit().putStringSet(KEY_MASTERED, current).apply()
    }

    fun recordQuizAnswer(isCorrect: Boolean) {
        val newTotal = _totalQuizAnswered.value + 1
        _totalQuizAnswered.value = newTotal
        prefs.edit().putInt(KEY_QUIZ_TOTAL, newTotal).apply()

        if (isCorrect) {
            val newScore = _quizScore.value + 1
            _quizScore.value = newScore
            prefs.edit().putInt(KEY_QUIZ_SCORE, newScore).apply()
        }
    }

    fun resetStats() {
        _quizScore.value = 0
        _totalQuizAnswered.value = 0
        prefs.edit().putInt(KEY_QUIZ_SCORE, 0).putInt(KEY_QUIZ_TOTAL, 0).apply()
    }

    companion object {
        private const val KEY_BOOKMARKS = "saved_bookmarks"
        private const val KEY_MASTERED = "saved_mastered"
        private const val KEY_QUIZ_SCORE = "quiz_score"
        private const val KEY_QUIZ_TOTAL = "quiz_total"
    }
}
