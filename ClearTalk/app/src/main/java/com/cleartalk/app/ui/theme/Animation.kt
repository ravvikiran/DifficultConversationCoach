package com.cleartalk.app.ui.theme

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.EaseInOut
import androidx.compose.animation.core.EaseOut
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally

/**
 * Shared animation specs for consistent motion throughout the app.
 * Gentle, non-jarring transitions that feel calm and intentional.
 */
object ClearTalkMotion {

    // Duration constants
    const val DURATION_SHORT = 200
    const val DURATION_MEDIUM = 350
    const val DURATION_LONG = 500

    // Spring specs for interactive elements
    val gentleSpring = spring<Float>(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessLow
    )

    val smoothSpring = spring<Float>(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness = Spring.StiffnessMediumLow
    )

    // Screen transitions
    fun enterFromRight(): EnterTransition {
        return slideInHorizontally(
            initialOffsetX = { fullWidth -> (fullWidth * 0.3f).toInt() },
            animationSpec = tween(DURATION_MEDIUM, easing = EaseOut)
        ) + fadeIn(
            animationSpec = tween(DURATION_MEDIUM, easing = EaseOut)
        )
    }

    fun exitToLeft(): ExitTransition {
        return slideOutHorizontally(
            targetOffsetX = { fullWidth -> -(fullWidth * 0.15f).toInt() },
            animationSpec = tween(DURATION_MEDIUM, easing = EaseInOut)
        ) + fadeOut(
            animationSpec = tween(DURATION_SHORT, easing = EaseInOut)
        )
    }

    fun enterFromLeft(): EnterTransition {
        return slideInHorizontally(
            initialOffsetX = { fullWidth -> -(fullWidth * 0.3f).toInt() },
            animationSpec = tween(DURATION_MEDIUM, easing = EaseOut)
        ) + fadeIn(
            animationSpec = tween(DURATION_MEDIUM, easing = EaseOut)
        )
    }

    fun exitToRight(): ExitTransition {
        return slideOutHorizontally(
            targetOffsetX = { fullWidth -> (fullWidth * 0.15f).toInt() },
            animationSpec = tween(DURATION_MEDIUM, easing = EaseInOut)
        ) + fadeOut(
            animationSpec = tween(DURATION_SHORT, easing = EaseInOut)
        )
    }

    // Bottom nav transitions — subtle fade
    fun tabEnter(): EnterTransition {
        return fadeIn(animationSpec = tween(DURATION_MEDIUM, easing = EaseOut)) +
            slideInVertically(
                initialOffsetY = { (it * 0.02f).toInt() },
                animationSpec = tween(DURATION_MEDIUM, easing = EaseOut)
            )
    }

    fun tabExit(): ExitTransition {
        return fadeOut(animationSpec = tween(DURATION_SHORT, easing = EaseInOut))
    }
}
