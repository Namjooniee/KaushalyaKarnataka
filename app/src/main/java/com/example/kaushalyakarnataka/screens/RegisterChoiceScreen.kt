package com.example.kaushalyakarnataka.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun RegisterChoiceScreen(navController: NavController) {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("Create Account", fontSize = 26.sp)

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                navController.navigate("customerRegister") },
                modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("Customer")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.navigate("workerRegister") },
                modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("Worker")
        }

    }
}