package com.cleartalk.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmark
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.outlined.TextSnippet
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
import com.cleartalk.app.ui.theme.ClearTalkMotion
import com.cleartalk.app.ui.tips.TipsScreen
import com.cleartalk.app.ui.tonechecker.ToneCheckerScreen

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    data object Home : Screen("home", "Home", Icons.Outlined.Home)
    data object Prepare : Screen("prepare", "Prepare", Icons.Outlined.TextSnippet)
    data object Rehearse : Screen("rehearse", "Rehearse", Icons.Outlined.RecordVoiceOver)
    data object Saved : Screen("saved", "Saved", Icons.Outlined.Bookmark)
    data object Tips : Screen("tips", "Tips", Icons.Outlined.Lightbulb)

    // Sub-screens (not in bottom nav)
    data object ContextInput : Screen("context_input/{scenarioType}", "Context", Icons.Outlined.TextSnippet) {
        fun createRoute(scenarioType: String) = "context_input/$scenarioType"
    }
    data object ScriptResult : Screen("script_result", "Your Script", Icons.Outlined.TextSnippet)
    data object ToneChecker : Screen("tone_checker", "Tone Checker", Icons.Outlined.TextSnippet)
    data object Share : Screen("share", "Share", Icons.Outlined.TextSnippet)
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
    modifier: Modifier = Modifier,
    onReplayTutorial: () -> Unit = {}
) {
    val viewModelStoreOwner = checkNotNull(LocalViewModelStoreOwner.current)
    val sharedPrepareViewModel: PrepareViewModel = hiltViewModel(viewModelStoreOwner)

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier,
        // Smooth transitions between screens
        enterTransition = { ClearTalkMotion.enterFromRight() },
        exitTransition = { ClearTalkMotion.exitToLeft() },
        popEnterTransition = { ClearTalkMotion.enterFromLeft() },
        popExitTransition = { ClearTalkMotion.exitToRight() }
    ) {
        // Main tabs use subtle fade transitions
        composable(
            route = Screen.Home.route,
            enterTransition = { ClearTalkMotion.tabEnter() },
            exitTransition = { ClearTalkMotion.tabExit() },
            popEnterTransition = { ClearTalkMotion.tabEnter() },
            popExitTransition = { ClearTalkMotion.tabExit() }
        ) {
            HomeScreen(
                onStartPreparing = {
                    sharedPrepareViewModel.resetState()
                    navController.navigate(Screen.Prepare.route)
                },
                onToneCheck = {
                    navController.navigate(Screen.ToneChecker.route)
                },
                onShare = {
                    navController.navigate(Screen.Share.route)
                },
                onReplayTutorial = onReplayTutorial
            )
        }

        composable(
            route = Screen.Prepare.route,
            enterTransition = { ClearTalkMotion.tabEnter() },
            exitTransition = { ClearTalkMotion.tabExit() },
            popEnterTransition = { ClearTalkMotion.tabEnter() },
            popExitTransition = { ClearTalkMotion.tabExit() }
        ) {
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

        composable(
            route = Screen.Rehearse.route,
            enterTransition = { ClearTalkMotion.tabEnter() },
            exitTransition = { ClearTalkMotion.tabExit() },
            popEnterTransition = { ClearTalkMotion.tabEnter() },
            popExitTransition = { ClearTalkMotion.tabExit() }
        ) {
            RehearsalScreen(
                prepareViewModel = sharedPrepareViewModel
            )
        }

        composable(
            route = Screen.Saved.route,
            enterTransition = { ClearTalkMotion.tabEnter() },
            exitTransition = { ClearTalkMotion.tabExit() },
            popEnterTransition = { ClearTalkMotion.tabEnter() },
            popExitTransition = { ClearTalkMotion.tabExit() }
        ) {
            SavedScreen()
        }

        composable(
            route = Screen.Tips.route,
            enterTransition = { ClearTalkMotion.tabEnter() },
            exitTransition = { ClearTalkMotion.tabExit() },
            popEnterTransition = { ClearTalkMotion.tabEnter() },
            popExitTransition = { ClearTalkMotion.tabExit() }
        ) {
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
