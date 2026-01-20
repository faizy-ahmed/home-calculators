package com.example.homecalculator

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.generalcalculator.FuelCalculatorScreen
import com.generalcalculator.MainScreen
import org.jetbrains.compose.resources.painterResource

import homecalculator.composeapp.generated.resources.Res
import homecalculator.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Main) }

    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            MaterialTheme {
                when (currentScreen) {
                    is Screen.Main -> MainScreen(
                        onNavigateToFuelCalculator = {
                            currentScreen = Screen.FuelCalculator
                        }
                    )
                    is Screen.FuelCalculator -> FuelCalculatorScreen(
                        onNavigateBack = {
                            currentScreen = Screen.Main
                        }
                    )
                }
            }
        }
    }
}

sealed class Screen {
    object Main : Screen()
    object FuelCalculator : Screen()
}