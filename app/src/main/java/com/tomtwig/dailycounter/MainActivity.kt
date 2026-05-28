package com.tomtwig.dailycounter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tomtwig.dailycounter.ui.counter.CounterScreen
import com.tomtwig.dailycounter.ui.nav.Destinations
import com.tomtwig.dailycounter.ui.settings.SettingsScreen
import com.tomtwig.dailycounter.ui.theme.DailyCounterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DailyCounterTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DailyCounterApp()
                }
            }
        }
    }
}

@Composable
private fun DailyCounterApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Destinations.COUNTER) {
        composable(Destinations.COUNTER) {
            CounterScreen(onOpenSettings = { navController.navigate(Destinations.SETTINGS) })
        }
        composable(Destinations.SETTINGS) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}
