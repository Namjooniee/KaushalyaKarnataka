package com.example.kaushalyakarnataka.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.compose.runtime.mutableIntStateOf

@Composable
fun ReviewScreen(
    workerName: String,
    navController: NavHostController
) {

    var reviewText by remember { mutableStateOf("") }
    var rating by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Rate Worker", fontSize = 26.sp)

        Spacer(modifier = Modifier.height(20.dp))

        Text("How was your experience with $workerName?")

        Spacer(modifier = Modifier.height(20.dp))

        Row {

            repeat(5) { index ->

                IconButton(onClick = { rating = index + 1 }) {

                    if (index < rating) {
                        Text("⭐", fontSize = 24.sp)
                    } else {
                        Text("☆", fontSize = 24.sp)
                    }

                }

            }

        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = reviewText,
            onValueChange = { reviewText = it },
            label = { Text("Write your review") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            reviewText = ""
            rating = 0
        }) {
            Text("Submit Review")
        }

    }

}
