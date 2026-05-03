package com.example.tempconverter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TemperatureApp()
        }
    }
}

@Composable
fun TemperatureApp() {

    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var selectedUnit by remember { mutableStateOf("Fahrenheit") }
    var expanded by remember { mutableStateOf(false) }

    val units = listOf("Celsius", "Fahrenheit", "Kelvin")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F4F8)),
        contentAlignment = Alignment.Center
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(10.dp)
        ) {

            Column(modifier = Modifier.padding(20.dp)) {

                Text(
                    "Temperature Converter",
                    fontSize = 20.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Input
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    label = { Text("Degrees") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(15.dp))

                // Dropdown
                Box {
                    OutlinedButton(onClick = { expanded = true }) {
                        Text(selectedUnit)
                    }

                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        units.forEach {
                            DropdownMenuItem(
                                text = { Text(it) },
                                onClick = {
                                    selectedUnit = it
                                    expanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Result
                Text("Result", fontSize = 14.sp, color = Color.Gray)

                Text(
                    text = result,
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Button
                Button(
                    onClick = {
                        result = convertTemp(input, selectedUnit)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Convert")
                }
            }
        }
    }
}

// Conversion Logic
fun convertTemp(input: String, unit: String): String {
    val temp = input.toDoubleOrNull() ?: return "⚠️ Enter valid number"

    return when (unit) {
        "Celsius" -> {
            val f = (temp * 9/5) + 32
            "%.2f °F".format(f)
        }
        "Fahrenheit" -> {
            val c = (temp - 32) * 5/9
            "%.2f °C".format(c)
        }
        else -> {
            val c = temp - 273.15
            "%.2f °C".format(c)
        }
    }
}