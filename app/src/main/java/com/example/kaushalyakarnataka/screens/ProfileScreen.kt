package com.example.kaushalyakarnataka.screens

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ProfileScreen(navController: NavController) {

    val context = LocalContext.current

    val sharedPref =
        context.getSharedPreferences(
            "user_prefs",
            Context.MODE_PRIVATE
        )

    val email =
        sharedPref.getString(
            "email",
            "No Email"
        )

    val role = sharedPref.getString(
        "role",
        ""
    )

    Scaffold(

        bottomBar = {
            BottomNavigationBar(navController)
        }

    ) { paddingValues ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),

            verticalArrangement = Arrangement.Center,

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            // 🔹 Profile Icon

            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Profile",
                modifier = Modifier.size(100.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 🔹 Title

            Text(
                text = "User Profile",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(10.dp))

            // 🔹 Email

            Text(
                text = email ?: "",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(30.dp))

            // 🔹 Booking History Button

            Button(
                onClick = {
                    navController.navigate("history")
                }
            ) {

                Text("Booking History")

            }

            if (role == "worker") {

                Spacer(modifier = Modifier.height(16.dp))

                Button(

                    onClick = {

                        navController.navigate(

                            "workerProfile/" +

                                    "Ramesh Kumar/" +

                                    "Electrician/" +

                                    "Bengaluru/" +

                                    "8 Years/" +

                                    "4.9/" +

                                    "₹400-₹700/" +

                                    "true"

                        )

                    }

                ) {

                    Text("View Worker Profile")

                }

            }


            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔹 Logout Button

            Button(

                onClick = {

                    sharedPref.edit().clear().apply()

                    navController.navigate("login") {

                        popUpTo("home") {
                            inclusive = true
                        }

                    }

                }

            ) {

                Text("Logout")

            }

        }

    }

