package com.example.hellocompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.example.hellocompose.ui.theme.HelloComposeTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            HelloComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

object Routes {
    const val HOME = "home"
    const val EXPLORE = "explore"
    const val PROFILE = "profile"
    const val DETAIL = "detail/{id}"
}

data class BottomNavItem(
    val title: String,
    val route: String,
    val icon: String
)

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val bottomNavItems = listOf(
        BottomNavItem(
            title = "Home",
            route = Routes.HOME,
            icon = "H"
        ),
        BottomNavItem(
            title = "Explore",
            route = Routes.EXPLORE,
            icon = "E"
        ),
        BottomNavItem(
            title = "Profile",
            route = Routes.PROFILE,
            icon = "P"
        )
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute =
        navBackStackEntry
            ?.destination
            ?.route

    val showBottomNavigation =
        currentRoute == Routes.HOME ||
                currentRoute == Routes.EXPLORE ||
                currentRoute == Routes.PROFILE

    Scaffold(
        bottomBar = {

            if (showBottomNavigation) {

                NavigationBar {

                    bottomNavItems.forEach { item ->

                        NavigationBarItem(
                            selected = currentRoute == item.route,

                            onClick = {

                                navController.navigate(item.route) {

                                    popUpTo(
                                        navController
                                            .graph
                                            .findStartDestination()
                                            .id
                                    ) {
                                        saveState = true
                                    }

                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },

                            icon = {
                                Text(
                                    text = item.icon,
                                    fontWeight = FontWeight.Bold
                                )
                            },

                            label = {
                                Text(item.title)
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {

            // =========================
            // HOME SCREEN
            // =========================

            composable(
                route = Routes.HOME,

                enterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { -it / 4 }
                    ) + fadeIn()
                },

                exitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { -it / 4 }
                    ) + fadeOut()
                }
            ) {

                HomeScreen()
            }

            // =========================
            // EXPLORE SCREEN
            // =========================

            composable(
                route = Routes.EXPLORE,

                enterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { it / 4 }
                    ) + fadeIn()
                },

                exitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { -it / 4 }
                    ) + fadeOut()
                }
            ) {

                ExploreScreen(
                    onArticleClick = { id ->

                        navController.navigate(
                            "detail/$id"
                        )
                    }
                )
            }

            // =========================
            // PROFILE SCREEN
            // =========================

            composable(
                route = Routes.PROFILE,

                enterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { it / 4 }
                    ) + fadeIn()
                },

                exitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { -it / 4 }
                    ) + fadeOut()
                }
            ) {

                ProfileScreen()
            }

            // =========================
            // DETAIL SCREEN
            // =========================

            composable(
                route = Routes.DETAIL,

                arguments = listOf(
                    navArgument("id") {
                        type = NavType.StringType
                    }
                ),

                deepLinks = listOf(
                    navDeepLink {
                        uriPattern =
                            "myapp://article/{id}"
                    }
                ),

                enterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { it }
                    ) + fadeIn()
                },

                exitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { it }
                    ) + fadeOut()
                }
            ) { backStackEntry ->

                val id =
                    backStackEntry
                        .arguments
                        ?.getString("id")
                        ?: "Unknown"

                DetailScreen(
                    articleId = id,

                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

@Composable
fun HomeScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Pertemuan 5",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Navigation",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Aplikasi multi-screen menggunakan Jetpack Compose Navigation.",
            modifier = Modifier.padding(top = 16.dp),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun ExploreScreen(
    onArticleClick: (Int) -> Unit
) {

    val photos = (1..12).toList()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Text(
            text = "Explore",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),

            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = 12.dp,
                    end = 12.dp
                ),

            horizontalArrangement =
                Arrangement.spacedBy(12.dp),

            verticalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            items(photos) { id ->

                PhotoCard(
                    id = id,

                    onClick = {
                        onArticleClick(id)
                    }
                )
            }
        }
    }
}

@Composable
fun PhotoCard(
    id: Int,
    onClick: () -> Unit
) {

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {

        Column {

            Image(
                painter = painterResource(
                    id = android.R.drawable.ic_menu_gallery
                ),

                contentDescription =
                    "Placeholder $id",

                contentScale =
                    ContentScale.Crop,

                modifier = Modifier
                    .fillMaxWidth()
                    .size(160.dp)
            )

            Text(
                text = "Article $id",

                modifier = Modifier.padding(12.dp),

                style =
                    MaterialTheme
                        .typography
                        .titleMedium
            )
        }
    }
}

@Composable
fun ProfileScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(
                id = android.R.drawable.sym_def_app_icon
            ),

            contentDescription = "Profile",

            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        Text(
            text = "Michael Yulianto Tamba",

            style =
                MaterialTheme
                    .typography
                    .headlineSmall,

            fontWeight = FontWeight.Bold,

            modifier =
                Modifier.padding(top = 16.dp)
        )

        Text(
            text = "01082240012",

            style =
                MaterialTheme
                    .typography
                    .bodyLarge,

            color =
                MaterialTheme
                    .colorScheme
                    .onSurfaceVariant
        )
    }
}

@Composable
fun DetailScreen(
    articleId: String,
    onBack: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Detail Article",

                style =
                    MaterialTheme
                        .typography
                        .headlineLarge,

                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Article ID: $articleId",

                style =
                    MaterialTheme
                        .typography
                        .titleLarge
            )

            Text(
                text =
                    "Halaman ini dapat dibuka melalui Explore maupun melalui deep link.",

                textAlign = TextAlign.Center,

                style =
                    MaterialTheme
                        .typography
                        .bodyLarge
            )

            Button(
                onClick = onBack
            ) {

                Text("Kembali")
            }
        }
    }
}