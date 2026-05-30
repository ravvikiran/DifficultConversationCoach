package com.cleartalk.app.ui.tutorial

import androidx.lifecycle.ViewModel
import com.cleartalk.app.data.local.TutorialPreferences
import com.cleartalk.app.engine.ToneChecker
import com.cleartalk.app.model.ToneIssue
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class TutorialViewModel @Inject constructor(
    private val tutorialPreferences: TutorialPreferences,
    private val toneChecker: ToneChecker
) : ViewModel() {

    private val _currentPage = MutableStateFlow(0)
    val currentPage: StateFlow<Int> = _currentPage.asStateFlow()

    private val _shouldShowTutorial = MutableStateFlow(!tutorialPreferences.hasCompletedTutorial)
    val shouldShowTutorial: StateFlow<Boolean> = _shouldShowTutorial.asStateFlow()

    // Interactive exercise state
    private val _exerciseText = MutableStateFlow("")
    val exerciseText: StateFlow<String> = _exerciseText.asStateFlow()

    private val _exerciseResults = MutableStateFlow<List<ToneIssue>>(emptyList())
    val exerciseResults: StateFlow<List<ToneIssue>> = _exerciseResults.asStateFlow()

    private val _hasTriedExercise = MutableStateFlow(false)
    val hasTriedExercise: StateFlow<Boolean> = _hasTriedExercise.asStateFlow()

    val totalPages = 7

    fun nextPage() {
        val current = _currentPage.value
        if (current < totalPages - 1) {
            _currentPage.value = current + 1
            tutorialPreferences.tutorialProgress = current + 1
        }
    }

    fun previousPage() {
        val current = _currentPage.value
        if (current > 0) {
            _currentPage.value = current - 1
        }
    }

    fun goToPage(page: Int) {
        if (page in 0 until totalPages) {
            _currentPage.value = page
        }
    }

    fun completeTutorial() {
        tutorialPreferences.hasCompletedTutorial = true
        _shouldShowTutorial.value = false
    }

    fun skipTutorial() {
        tutorialPreferences.hasCompletedTutorial = true
        _shouldShowTutorial.value = false
    }

    fun replayTutorial() {
        tutorialPreferences.resetTutorial()
        _currentPage.value = 0
        _shouldShowTutorial.value = true
        _exerciseText.value = ""
        _exerciseResults.value = emptyList()
        _hasTriedExercise.value = false
    }

    // Interactive exercise: user types text and sees tone analysis
    fun updateExerciseText(text: String) {
        _exerciseText.value = text
    }

    fun runExercise() {
        val text = _exerciseText.value
        if (text.isNotBlank()) {
            _exerciseResults.value = toneChecker.checkTone(text)
            _hasTriedExercise.value = true
        }
    }

    fun tryExampleText(example: String) {
        _exerciseText.value = example
        _exerciseResults.value = toneChecker.checkTone(example)
        _hasTriedExercise.value = true
    }
}
