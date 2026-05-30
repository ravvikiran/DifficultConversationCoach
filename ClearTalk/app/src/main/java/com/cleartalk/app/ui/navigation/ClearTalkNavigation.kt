package com.cleartalk.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.TextSnippet
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.cleartalk.app.ui.home.HomeScreen
import com.cleartalk.app.ui.prepare.ContextInputScreen
import com.cleartalk.app.ui.prepare.PrepareViewModel
import com.cleartalk.app.ui.prepare.ScenarioSelectionScreen
import com.cleartalk.app.ui.prepare.ScriptResultScreen
import com.cleartalk.app.ui.rehearse.RehearsalScreen
import com.cleartalk.app.ui.saved.SavedScreen
import com.cleartalk.app.ui.share.ShareScreen
import com.cleartalk.app.ui.tips.TipsScreen
import com.cleartalk.app.ui.tonechecker.ToneCheckerScreen

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    data object Home : Screen("home", "Home", Icons.Default.Home)
    data object Prepare : Screen("prepare", "Prepare", Icons.Default.TextSnippet)
    data object Rehearse : Screen("rehearse", "Rehearse", Icons.Default.RecordVoiceOver)
    data object Saved : Screen("saved", "Saved", Icons.Default.Bookmark)
    data object Tips : Screen("tips", "Tips", Icons.Default.Lightbulb)

    // Sub-screens (not in bottom nav)
    data object ContextInput : Screen("context_input/{scenarioType}", "Context", Icons.Default.TextSnippet) {
        fun createRoute(scenarioType: String) = "context_input/$scenarioType"
    }
    data object ScriptResult : Screen("script_result", "Your Script", Icons.Default.TextSnippet)
    data object ToneChecker : Screen("tone_checker", "Tone Checker", Icons.Default.TextSnippet)
    data object Share : Screen("share", "Share", Icons.Default.TextSnippet)
}

val bottomNavScreens = listOf(
    Screen.Home,
    Screen.Prepare,
    Screen.Rehearse,
    Screen.Saved,
    Screen.Tips
)

@Composable
fun ClearTalkNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    // Share PrepareViewModel across the navigation graph by scoping to the activity
    val viewModelStoreOwner = checkNotNull(LocalViewModelStoreOwner.current)
    val sharedPrepareViewModel: PrepareViewModel = hiltViewModel(viewModelStoreOwner)

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onStartPreparing = {
                    // Reset state when starting a new preparation flow
                    sharedPrepareViewModel.resetState()
                    navController.navigate(Screen.Prepare.route)
                },
                onToneCheck = {
                    navController.navigate(Screen.ToneChecker.route)
                },
                onShare = {
                    navController.navigate(Screen.Share.route)
                }
            )
        }

        composable(Screen.Prepare.route) {
            ScenarioSelectionScreen(
                onScenarioSelected = { scenarioType ->
                    navController.navigate(Screen.ContextInput.createRoute(scenarioType.name))
                }
            )
        }

        composable(
            route = Screen.ContextInput.route,
            arguments = listOf(navArgument("scenarioType") { type = NavType.StringType })
        ) { backStackEntry ->
            val scenarioType = backStackEntry.arguments?.getString("scenarioType") ?: ""
            ContextInputScreen(
                scenarioTypeName = scenarioType,
                onScriptGenerated = {
                    navController.navigate(Screen.ScriptResult.route)
                },
                onBack = {
                    navController.popBackStack()
                },
                viewModel = sharedPrepareViewModel
            )
        }

        composable(Screen.ScriptResult.route) {
            ScriptResultScreen(
                onStartRehearsal = {
                    navController.navigate(Screen.Rehearse.route) {
                        popUpTo(Screen.Home.route)
                    }
                },
                onBack = {
                    navController.popBackStack()
                },
                viewModel = sharedPrepareViewModel
            )
        }

        composable(Screen.Rehearse.route) {
            RehearsalScreen(
                prepareViewModel = sharedPrepareViewModel
            )
        }

        composable(Screen.Saved.route) {
            SavedScreen()
        }

        composable(Screen.Tips.route) {
            TipsScreen()
        }

        composable(Screen.ToneChecker.route) {
            ToneCheckerScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Share.route) {
            ShareScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
