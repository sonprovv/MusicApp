package com.client.learnjetpack.presentation

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import androidx.core.view.WindowCompat
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.client.learnjetpack.R
import com.client.learnjetpack.common.Constants
import com.client.learnjetpack.presentation.components.SearchBar
import com.client.learnjetpack.presentation.genre.GenreScreen
import com.client.learnjetpack.presentation.musicdetail.MusicDetailScreen
import com.client.learnjetpack.presentation.user.UserScreen
import com.client.learnjetpack.presentation.newmusic.NewMusicScreen
import com.client.learnjetpack.presentation.ranking.RankingScreen
import com.client.learnjetpack.presentation.splash.SplashScreen
import com.client.learnjetpack.presentation.theme.LearnJetpackTheme
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    private val TAG = "MainActivity"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.navigationBarColor = android.graphics.Color.TRANSPARENT

        Log.d(TAG, "onCreate is called")
        enableEdgeToEdge()
        setContent {
            LearnJetpackTheme {
                SystemUiEffect()
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = ScreenRoute.Splash.route
                ) {
                    composable(ScreenRoute.Splash.route) {
                        SplashScreen(
                            onNavigateToMain = {
                                navController.navigate(ScreenRoute.Main.route) {
                                    popUpTo(ScreenRoute.Splash.route) { inclusive = true }
                                }
                            }
                        )
                    }
                    composable(ScreenRoute.Main.route) {
                        MainTabsScreen(
                            navController = navController
                        )
                    }
                    composable(
                        route = ScreenRoute.PlayMusic.route,
                        arguments = listOf(
                            navArgument("songId") { type = NavType.LongType }
                        )
                    ) { backStackEntry ->
                        val songId = backStackEntry.arguments?.getLong("songId") ?: 0L
                        MusicDetailScreen(
                            songId = songId,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart is called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop is called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause is called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy is called")
    }

}

@Composable
fun MainTabsScreen(
    navController: NavHostController
) {
    // Remember pager state for smooth transitions
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { 4 } // We have 4 screens
    )
    val scope = rememberCoroutineScope()

    // Main app with pager and bottom nav
    Scaffold(
        contentWindowInsets = WindowInsets(0),
        bottomBar = {
            BottomNavigationBar(
                selectedIndex = pagerState.currentPage,
                onItemSelected = { index ->
                    scope.launch {
                        // Animate to selected page
                        pagerState.animateScrollToPage(index)
                    }
                }
            )
        }
    ) { paddingValues ->
        HorizontalPagerContainer(
            pagerState = pagerState,
            padding = paddingValues,
            onNavigateToPlay = { songId ->
                navController.navigate(ScreenRoute.PlayMusic.createRoute(songId))
            }
        )
    }
}


@Composable
fun HorizontalPagerContainer(
    pagerState: androidx.compose.foundation.pager.PagerState,
    padding: PaddingValues,
    onNavigateToPlay: (Long) -> Unit
) {
    HorizontalPager(
        state = pagerState,
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues = padding),
        userScrollEnabled = true // Allow swipe gestures
    ) { page ->
        // Display screen based on page index
        when (page) {
            0 -> UserScreen()
            1 -> NewMusicScreen(
                onNavigateToPlay = onNavigateToPlay
            )
            2 -> RankingScreen()
            3 -> GenreScreen()
        }
    }
}

@Composable
fun BottomNavigationBar(
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit
) {
    Surface(
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .height(80.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.Bottom
        ) {
            Constants.BottomNavItems.forEachIndexed { index, navItem ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(
                            onClick = { onItemSelected(index) },
                            indication = null, // No ripple effect
                            interactionSource = remember { MutableInteractionSource() }
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Icon(
                        painter = painterResource(id = navItem.icon),
                        contentDescription = navItem.label,
                        tint = if (selectedIndex == index) 
                            colorResource(R.color.primary500) 
                        else 
                            Color.Black
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = navItem.label,
                        color = if (selectedIndex == index) 
                            colorResource(R.color.primary500) 
                        else 
                            Color.Black,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
fun SystemUiEffect() {
    val systemUiController = rememberSystemUiController()

    SideEffect {
        systemUiController.setStatusBarColor(
            color = Color.Transparent,
            darkIcons = true
        )
        systemUiController.setNavigationBarColor(
            color = Color.Transparent,
            darkIcons = true
        )
    }
}
