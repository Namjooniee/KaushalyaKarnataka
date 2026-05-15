package com.example.kaushalyakarnataka.screens

import android.widget.Toast
import com.google.firebase.firestore.FirebaseFirestore
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    workerName: String,
    navController: NavController
) {

    var selectedService by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf("") }
    var selectedTime by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    var showDialog by remember { mutableStateOf(false) }

    val db = FirebaseFirestore.getInstance()

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Book Worker")
                },

                navigationIcon = {

                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {

                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = null
                        )

                    }

                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1E3A8A),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )

            )

        },

        // 🔹 Bottom Navigation



    ) { paddingValues ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
                .padding(paddingValues)
                .padding(16.dp),

            verticalArrangement = Arrangement.spacedBy(16.dp)

        ) {

            // 🔹 Worker Card

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFEDE7F6)
                )
            ) {

                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.size(60.dp),
                        tint = Color(0xFF1E3A8A)
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {

                        Text(
                            text = "Booking Worker",
                            color = Color.Gray
                        )

                        Text(
                            text = workerName,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                    }

                }

            }

            // 🔹 Service Field

            OutlinedTextField(
                value = selectedService,
                onValueChange = {
                    selectedService = it
                },
                label = {
                    Text("Service Needed")
                },
                leadingIcon = {
                    Icon(Icons.Default.Build, contentDescription = null)
                },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            // 🔹 Date Field

            OutlinedTextField(
                value = selectedDate,
                onValueChange = {
                    selectedDate = it
                },
                label = {
                    Text("Preferred Date")
                },
                placeholder = {
                    Text("DD/MM/YYYY")
                },
                leadingIcon = {
                    Icon(Icons.Default.DateRange, contentDescription = null)
                },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            // 🔹 Time Field

            OutlinedTextField(
                value = selectedTime,
                onValueChange = {
                    selectedTime = it
                },
                label = {
                    Text("Preferred Time")
                },
                placeholder = {
                    Text("10:00 AM")
                },
                leadingIcon = {
                    Icon(Icons.Default.DateRange, contentDescription = null)
                },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            // 🔹 Address Field

            OutlinedTextField(
                value = address,
                onValueChange = {
                    address = it
                },
                label = {
                    Text("Address")
                },
                leadingIcon = {
                    Icon(Icons.Default.LocationOn, contentDescription = null)
                },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 🔹 Booking Summary

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Booking Summary",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Worker: $workerName",
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Estimated Charge: ₹300 - ₹500",
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Service Status: Pending",
                        color = Color(0xFFFB8C00)
                    )

                }

            }

            Spacer(modifier = Modifier.height(8.dp))

            // 🔹 Confirm Button

            Button(

                onClick = {

                    if (
                        selectedService.isNotBlank() &&
                        selectedDate.isNotBlank() &&
                        selectedTime.isNotBlank() &&
                        address.isNotBlank()
                    )
                    {

                        val booking = hashMapOf(

                            "workerName" to workerName,
                            "service" to selectedService,
                            "date" to selectedDate,
                            "time" to selectedTime,
                            "address" to address,
                            "status" to "Pending"

                        )

                        db.collection("bookings")
                            .add(booking)

                            .addOnSuccessListener {

                                Toast.makeText(
                                    navController.context,
                                    "Booking Saved",
                                    Toast.LENGTH_SHORT
                                ).show()

                                showDialog = true

                            }

                            .addOnFailureListener { e ->

                                Toast.makeText(
                                    navController.context,
                                    e.message,
                                    Toast.LENGTH_LONG
                                ).show()

                            }

                    }

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),

                shape = RoundedCornerShape(14.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1E3A8A)
                )

            ) {

                Text(
                    text = "Confirm Booking",
                    fontSize = 18.sp
                )

            }

        }

    }

    // 🔹 Success Dialog

    if (showDialog) {

        AlertDialog(

            onDismissRequest = {
                showDialog = false
            },

            confirmButton = {

                TextButton(
                    onClick = {

                        showDialog = false

                        navController.navigate("history") {

                            popUpTo("home")

                        }

                    }
                ) {

                    Text("OK")

                }

            },

            title = {
                Text("Booking Confirmed")
            },

            text = {
                Text(
                    "Your booking request has been submitted successfully."
                )
            }

        )

    }

}