package com.example.kaushalyakarnataka.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navController: NavController
) {

    val context =
        androidx.compose.ui.platform.LocalContext.current

    val sharedPref =
        context.getSharedPreferences(
            "user_prefs",
            Context.MODE_PRIVATE
        )

    val savedEmail =
        sharedPref.getString("email", null)

    LaunchedEffect(Unit) {

        delay(2000)

        if (savedEmail != null) {

            navController.navigate("home") {

                popUpTo("splash") {
                    inclusive = true
                }

            }

        } else {

            navController.navigate("login") {

                popUpTo("splash") {
                    inclusive = true
                }

            }

        }

    }

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    colors = listOf(
                        Color(0xFF1E3A8A),
                        Color(0xFF673AB7)
                    )

                )

            ),

        contentAlignment = Alignment.Center

    ) {

        Column(

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Icon(

                imageVector = Icons.Default.Build,

                contentDescription = null,

                tint = Color.White,

                modifier = Modifier.size(100.dp)

            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(

                text = "Kaushalya Karnataka",

                color = Color.White,

                fontSize = 30.sp

            )

            Spacer(modifier = Modifier.height(16.dp))

            CircularProgressIndicator(
                color = Color.White
            )

        }

    }

}