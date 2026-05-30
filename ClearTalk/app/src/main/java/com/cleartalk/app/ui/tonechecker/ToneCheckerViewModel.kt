package com.cleartalk.app.ui.tonechecker

import androidx.lifecycle.ViewModel
import com.cleartalk.app.engine.ToneChecker
import com.cleartalk.app.model.ToneIssue
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ToneCheckerViewModel @Inject constructor(
    private val toneChecker: ToneChecker
) : ViewModel() {

    private val _inputText = MutableStateFlow("")
    val inputText: StateFlow<String> = _inputText.asStateFlow()

    private val _issues = MutableStateFlow<List<ToneIssue>>(emptyList())
    val issues: StateFlow<List<ToneIssue>> = _issues.asStateFlow()

    private val _hasChecked = MutableStateFlow(false)
    val hasChecked: StateFlow<Boolean> = _hasChecked.asStateFlow()

    fun updateText(text: String) {
        _inputText.value = text
        _hasChecked.value = false
    }

    fun checkTone() {
        val text = _inputText.value
        if (text.isNotBlank()) {
            _issues.value = toneChecker.checkTone(text)
            _hasChecked.value = true
        }
    }

    fun clear() {
        _inputText.value = ""
        _issues.value = emptyList()
        _hasChecked.value = false
    }
}
