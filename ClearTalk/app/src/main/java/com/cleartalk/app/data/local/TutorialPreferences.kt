package com.cleartalk.app.data.local

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages tutorial/onboarding state using SharedPreferences.
 * Tracks whether the user has completed the tutorial so it only shows once.
 */
@Singleton
class TutorialPreferences @Inject constructor(
    @ApplicationContext context: Context
) {
    private val prefs: SharedPreferences = context.getSharedPreferences(
        PREFS_NAME, Context.MODE_PRIVATE
    )

    var hasCompletedTutorial: Boolean
        get() = prefs.getBoolean(KEY_TUTORIAL_COMPLETED, false)
        set(value) = prefs.edit().putBoolean(KEY_TUTORIAL_COMPLETED, value).apply()

    var tutorialProgress: Int
        get() = prefs.getInt(KEY_TUTORIAL_PROGRESS, 0)
        set(value) = prefs.edit().putInt(KEY_TUTORIAL_PROGRESS, value).apply()

    fun resetTutorial() {
        prefs.edit()
            .putBoolean(KEY_TUTORIAL_COMPLETED, false)
            .putInt(KEY_TUTORIAL_PROGRESS, 0)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "cleartalk_tutorial"
        private const val KEY_TUTORIAL_COMPLETED = "tutorial_completed"
        private const val KEY_TUTORIAL_PROGRESS = "tutorial_progress"
    }
}
