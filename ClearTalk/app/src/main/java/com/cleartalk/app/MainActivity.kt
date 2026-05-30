package com.cleartalk.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.cleartalk.app.ui.components.ClearTalkBottomBar
import com.cleartalk.app.ui.navigation.ClearTalkNavigation
import com.cleartalk.app.ui.navigation.Screen
import com.cleartalk.app.ui.navigation.bottomNavScreens
import com.cleartalk.app.ui.theme.ClearTalkTheme
import com.cleartalk.app.ui.tutorial.TutorialScreen
import com.cleartalk.app.ui.tutorial.TutorialViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            ClearTalkTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val tutorialViewModel: TutorialViewModel = hiltViewModel()
                    val showTutorial by tutorialViewModel.shouldShowTutorial.collectAsState()

                    if (showTutorial) {
                        TutorialScreen(
                            onTutorialComplete = { /* State handled by ViewModel */ },
                            viewModel = tutorialViewModel
                        )
                    } else {
                        val navController = rememberNavController()
                        val navBackStackEntry by navController.currentBackStackEntryAsState()
                        val currentRoute = navBackStackEntry?.destination?.route
                        val showBottomBar = bottomNavScreens.any { it.route == currentRoute }

                        Scaffold(
                            modifier = Modifier.fillMaxSize(),
                            containerColor = MaterialTheme.colorScheme.background,
                            bottomBar = {
                                AnimatedVisibility(
                                    visible = showBottomBar,
                                    enter = slideInVertically(initialOffsetY = { it }),
                                    exit = slideOutVertically(targetOffsetY = { it })
                                ) {
                                    ClearTalkBottomBar(
                                        currentRoute = currentRoute,
                                        onNavigate = { screen ->
                                            navController.navigate(screen.route) {
                                                popUpTo(Screen.Home.route) {
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    )
                                }
                            }
                        ) { innerPadding ->
                            ClearTalkNavigation(
                                navController = navController,
                                modifier = Modifier.padding(innerPadding),
                                onReplayTutorial = { tutorialViewModel.replayTutorial() }
                            )
                        }
                    }
                }
            }
        }
    }
}
