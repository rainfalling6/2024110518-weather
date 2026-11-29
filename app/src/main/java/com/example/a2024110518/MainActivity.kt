package com.example.a2024110518

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a2024110518.ui.CityListScreen
import com.example.a2024110518.ui.WeatherDetailScreen
import com.example.a2024110518.ui.theme.李逸凡2024110518Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            李逸凡2024110518Theme(darkTheme = false) {
                WeatherApp()
            }
        }
    }
}

/**
 * 应用导航：城市列表 -> 天气详情。
 */
@Composable
fun WeatherApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "cities"
    ) {
        composable("cities") {
            CityListScreen(
                onCityClick = { city ->
                    navController.navigate("weather/${city.id}")
                }
            )
        }
        composable(
            route = "weather/{cityId}",
            arguments = listOf(navArgument("cityId") { type = NavType.StringType })
        ) { backStackEntry ->
            WeatherDetailScreen(
                cityId = backStackEntry.arguments?.getString("cityId").orEmpty(),
                onBack = { navController.popBackStack() }
            )
        }
    }
}
