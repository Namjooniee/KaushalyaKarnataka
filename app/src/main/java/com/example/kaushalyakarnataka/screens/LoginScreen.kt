package com.example.kaushalyakarnataka.screens

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.auth.FirebaseAuth
import android.widget.Toast
import android.content.Context
import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.compose.material3.TextFieldDefaults

@Composable
fun LoginScreen(navController: NavHostController) {

    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    val auth = FirebaseAuth.getInstance()

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var emailError by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }

    // Auto login
    LaunchedEffect(Unit) {

        val savedEmail = sharedPref.getString("email", "")
        val savedPassword = sharedPref.getString("password", "")

        if (!savedEmail.isNullOrEmpty() && !savedPassword.isNullOrEmpty()) {
            navController.navigate("home")
        }

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F2F2)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            shape = RoundedCornerShape(20.dp)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Icon(
                    imageVector = Icons.Default.Build,
                    contentDescription = "App Logo",
                    modifier = Modifier.size(60.dp),
                    tint = Color(0xFF1E3A8A)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Kaushalya Karnataka",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Skill is the future",
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(24.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        emailError = ""
                    },
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = emailError.isNotEmpty(),
                    shape = RoundedCornerShape(12.dp),

                            colors = TextFieldDefaults.colors(
                                focusedIndicatorColor = Color(0xFF1E3A8A),
                                unfocusedIndicatorColor = Color.Gray
                )
                )

                if (emailError.isNotEmpty()) {
                    Text(
                        text = emailError,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        passwordError = ""
                    },
                    label = { Text("Password") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    isError = passwordError.isNotEmpty(),
                    shape = RoundedCornerShape(12.dp),

                            colors = TextFieldDefaults.colors(
                                focusedIndicatorColor = Color(0xFF1E3A8A),
                                unfocusedIndicatorColor = Color.Gray
                )
                )

                if (passwordError.isNotEmpty()) {
                    Text(
                        text = passwordError,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = {
                        navController.navigate("forgot")
                    }) {
                        Text("Forgot Password?")
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {

                        if (email.isBlank()) {
                            emailError = "Enter email"
                        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                            emailError = "Enter valid email"
                        }

                        if (password.isBlank()) {
                            passwordError = "Enter password"
                        }

                        if (Patterns.EMAIL_ADDRESS.matcher(email)
                                .matches() && password.isNotBlank()
                        )
                        {

                            auth.signInWithEmailAndPassword(
                                email,
                                password
                            )

                                .addOnCompleteListener { task ->

                                    if (task.isSuccessful) {

                                        sharedPref.edit()
                                            .putString("email", email)
                                            .putString("password", password)
                                            .apply()

                                        Toast.makeText(
                                            context,
                                            "Login Successful",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        val db = FirebaseFirestore.getInstance()

                                        db.collection("workers")

                                            .whereEqualTo("email", email)

                                            .get()

                                            .addOnSuccessListener { result ->

                                                if (result.isEmpty) {

                                                    sharedPref.edit()
                                                        .putString("role", "customer")
                                                        .apply()

                                                } else {

                                                    sharedPref.edit()
                                                        .putString("role", "worker")
                                                        .apply()

                                                }

                                                navController.navigate("home")

                                            }

                                        navController.navigate("home")

                                    } else {

                                        Toast.makeText(
                                            context,
                                            task.exception?.message ?: "Login Failed",
                                            Toast.LENGTH_LONG
                                        ).show()

                                    }

                                }

                        }

                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1E3A8A)
                    )
                ) {
                    Text("Login")
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row {
                    Text("Don't have an account? ")

                    TextButton(onClick = {
                        navController.navigate("registerChoice")
                    }) {
                        Text("Register New Account")
                    }
                }

            }
        }

        }

    }

}