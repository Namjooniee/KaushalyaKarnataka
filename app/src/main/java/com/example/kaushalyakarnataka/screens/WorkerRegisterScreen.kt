package com.example.kaushalyakarnataka.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun WorkerRegisterScreen(navController: NavController) {

    var name by remember { mutableStateOf("") }

    var skill by remember { mutableStateOf("") }

    var city by remember { mutableStateOf("") }

    var email by remember { mutableStateOf("") }

    var password by remember { mutableStateOf("") }

    val auth = FirebaseAuth.getInstance()

    val db = FirebaseFirestore.getInstance()

    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Text(
            text = "Worker Registration",
            fontSize = 26.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Full Name

        OutlinedTextField(

            value = name,

            onValueChange = {
                name = it
            },

            label = {
                Text("Full Name")
            },

            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(10.dp))

        // Email

        OutlinedTextField(

            value = email,

            onValueChange = {
                email = it
            },

            label = {
                Text("Email")
            },

            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(10.dp))

        // Skill

        OutlinedTextField(

            value = skill,

            onValueChange = {
                skill = it
            },

            label = {
                Text("Skill Category")
            },

            placeholder = {
                Text("Electrician, Plumber etc.")
            },

            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(10.dp))

        // City

        OutlinedTextField(

            value = city,

            onValueChange = {
                city = it
            },

            label = {
                Text("City")
            },

            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(10.dp))

        // Password

        OutlinedTextField(

            value = password,

            onValueChange = {
                password = it
            },

            label = {
                Text("Password")
            },

            modifier = Modifier.fillMaxWidth()

        )

        Spacer(modifier = Modifier.height(24.dp))

        // Register Button

        Button(

            onClick = {

                // Validation

                if (

                    name.isBlank() ||
                    email.isBlank() ||
                    password.isBlank() ||
                    skill.isBlank() ||
                    city.isBlank()

                ) {

                    Toast.makeText(
                        navController.context,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                    ).show()

                    return@Button

                }

                // Firebase Registration

                auth.createUserWithEmailAndPassword(
                    email,
                    password
                )

                    .addOnCompleteListener { task ->

                        if (task.isSuccessful) {

                            val workerId =
                                auth.currentUser?.uid ?: ""

                            val worker = hashMapOf(

                                "name" to name,

                                "email" to email,

                                "skill" to skill,

                                "city" to city,

                                "role" to "worker"

                            )

                            db.collection("workers")

                                .document(workerId)

                                .set(worker)

                                .addOnSuccessListener {

                                    Toast.makeText(
                                        navController.context,
                                        "Worker Registered",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    navController.navigate("login")

                                }

                                .addOnFailureListener {

                                    Toast.makeText(
                                        navController.context,
                                        "Failed to save worker",
                                        Toast.LENGTH_LONG
                                    ).show()

                                }

                        } else {

                            Toast.makeText(
                                navController.context,
                                task.exception?.message
                                    ?: "Registration Failed",
                                Toast.LENGTH_LONG
                            ).show()

                        }

                    }

            },

            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)

        ) {

            Text(
                text = "Register Worker",
                fontSize = 18.sp
            )

        }

    }

}