package com.cleartalk.app.ui.rehearse

import androidx.lifecycle.ViewModel
import com.cleartalk.app.engine.RehearsalEngine
import com.cleartalk.app.model.RehearsalStep
import com.cleartalk.app.model.ScenarioType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class RehearsalViewModel @Inject constructor(
    private val rehearsalEngine: RehearsalEngine
) : ViewModel() {

    private val _steps = MutableStateFlow<List<RehearsalStep>>(emptyList())
    val steps: StateFlow<List<RehearsalStep>> = _steps.asStateFlow()

    private val _currentStepIndex = MutableStateFlow(0)
    val currentStepIndex: StateFlow<Int> = _currentStepIndex.asStateFlow()

    private val _currentScenarioType = MutableStateFlow<ScenarioType?>(null)
    val currentScenarioType: StateFlow<ScenarioType?> = _currentScenarioType.asStateFlow()

    private val _showTip = MutableStateFlow(false)
    val showTip: StateFlow<Boolean> = _showTip.asStateFlow()

    // Track the highest step index the user has reached
    private val _maxStepReached = MutableStateFlow(0)
    val maxStepReached: StateFlow<Int> = _maxStepReached.asStateFlow()

    fun loadRehearsal(scenarioType: ScenarioType) {
        // Avoid reloading if already loaded for this scenario
        if (_currentScenarioType.value == scenarioType && _steps.value.isNotEmpty()) return

        _currentScenarioType.value = scenarioType
        _steps.value = rehearsalEngine.getRehearsalSteps(scenarioType)
        _currentStepIndex.value = 0
        _maxStepReached.value = 0
        _showTip.value = false
    }

    fun nextStep() {
        val currentIndex = _currentStepIndex.value
        val totalSteps = _steps.value.size
        if (currentIndex < totalSteps - 1) {
            _currentStepIndex.value = currentIndex + 1
            _showTip.value = false
            // Track progress
            if (_currentStepIndex.value > _maxStepReached.value) {
                _maxStepReached.value = _currentStepIndex.value
            }
        }
    }

    fun previousStep() {
        val currentIndex = _currentStepIndex.value
        if (currentIndex > 0) {
            _currentStepIndex.value = currentIndex - 1
            _showTip.value = false
        }
    }

    fun toggleTip() {
        _showTip.value = !_showTip.value
    }

    fun isLastStep(): Boolean {
        return _currentStepIndex.value >= _steps.value.size - 1
    }

    fun isFirstStep(): Boolean {
        return _currentStepIndex.value == 0
    }

    /**
     * Returns the number of steps the user has completed (viewed).
     * A step is "completed" once the user has navigated to it.
     */
    fun getStepsCompleted(): Int {
        // +1 because maxStepReached is 0-indexed, and the user has at least seen step 0
        return if (_steps.value.isEmpty()) 0 else _maxStepReached.value + 1
    }
}
