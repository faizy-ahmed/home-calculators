package com.generalcalculator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.serialization.StringFormat

@Composable
fun FuelCalculatorScreen(
    onNavigateBack: () -> Unit
) {
    var startReading by remember { mutableStateOf("") }
    var endReading by remember { mutableStateOf("") }
    var fuelPricePerLiter by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<String?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onNavigateBack) {
                Text("← Back", fontSize = 16.sp)
            }
            Text(
                text = "Fuel Price Calculator",
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 24.sp,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Start Reading Input
        OutlinedTextField(
            value = startReading,
            onValueChange = { 
                startReading = it
                errorMessage = null
                result = null
            },
            label = { Text("Start Meter Reading (km)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
//                keyboardType = androidx.compose.foundation.text.KeyboardType.Number
            )
        )
        
        // End Reading Input
        OutlinedTextField(
            value = endReading,
            onValueChange = { 
                endReading = it
                errorMessage = null
                result = null
            },
            label = { Text("End Meter Reading (km)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                //keyboardType = androidx.compose.foundation.text.KeyboardType.Number
            )
        )
        
        // Fuel Price Input
        OutlinedTextField(
            value = fuelPricePerLiter,
            onValueChange = { 
                fuelPricePerLiter = it
                errorMessage = null
                result = null
            },
            label = { Text("Fuel Price per Liter") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                //keyboardType = androidx.compose.foundation.text.KeyboardType.Decimal
            )
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Calculate Button
        Button(
            onClick = {
                errorMessage = null
                result = null
                
                val start = startReading.toDoubleOrNull()
                val end = endReading.toDoubleOrNull()
                val price = fuelPricePerLiter.toDoubleOrNull()
                
                when {
                    start == null -> errorMessage = "Please enter a valid start reading"
                    end == null -> errorMessage = "Please enter a valid end reading"
                    price == null -> errorMessage = "Please enter a valid fuel price"
                    end < start -> errorMessage = "End reading must be greater than start reading"
                    else -> {
                        val distance = end - start
                        val totalCost = distance * price
                        result = "Distance: $distance km\nTotal Cost: $totalCost"
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "Calculate",
                fontSize = 18.sp
            )
        }
        
        // Error Message
        errorMessage?.let { error ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
        
        // Result
        result?.let { res ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Text(
                    text = res,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}
