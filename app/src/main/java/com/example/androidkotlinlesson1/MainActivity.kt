package com.example.androidkotlinlesson1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.androidkotlinlesson1.ui.theme.AndroidKotlinLesson1Theme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidKotlinLesson1Theme {
                CounterScreen()
            }
        }
    }
}

@Composable
fun CounterScreen() {
    // State: remember and mutableStateOf for counter
    var counter by remember { mutableStateOf(0) }

    // Snackbar state
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Title
            Text(
                text = "Counter App",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Counter Display
            Card(
                modifier = Modifier
                    .size(200.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$counter",
                        style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Buttons Row
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Decrement Button
                Button(
                    onClick = {
                        counter--
                        // Event: Show snackbar
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                message = "Decremented to $counter",
                                duration = SnackbarDuration.Short
                            )
                        }
                    },
                    modifier = Modifier.width(120.dp)
                ) {
                    Text("-")
                }

                // Increment Button
                Button(
                    onClick = {
                        counter++
                        // Event: Show snackbar
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                message = "Incremented to $counter",
                                duration = SnackbarDuration.Short
                            )
                        }
                    },
                    modifier = Modifier.width(120.dp)
                ) {
                    Text("+")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Reset Button
            OutlinedButton(
                onClick = {
                    counter = 0
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = "Counter reset!",
                            duration = SnackbarDuration.Short
                        )
                    }
                },
                modifier = Modifier.width(256.dp)
            ) {
                Text("Reset")
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Info Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Lesson 1: State & Events",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "• Using remember & mutableStateOf\n" +
                                "• Handling button click events\n" +
                                "• Material 3 components (Card, Button, Snackbar)\n" +
                                "• Modifier usage",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CounterScreenPreview() {
    AndroidKotlinLesson1Theme {
        CounterScreen()
    }
}