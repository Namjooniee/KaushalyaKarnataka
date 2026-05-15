package com.example.kaushalyakarnataka.screens

import androidx.compose.runtime.*
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QueryDocumentSnapshot
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class Booking(
    val workerName: String,
    val service: String,
    val date: String,
    val status: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingHistoryScreen(
    navController: NavController
) {

    var bookings by remember {
        mutableStateOf(listOf<Booking>())
    }

    val db = FirebaseFirestore.getInstance()

    LaunchedEffect(Unit) {

        db.collection("bookings")

            .get()

            .addOnSuccessListener { result ->

                val bookingList = mutableListOf<Booking>()

                for (document in result) {

                    val booking = Booking(

                        workerName =
                            document.getString("workerName") ?: "",

                        service =
                            document.getString("service") ?: "",

                        date =
                            document.getString("date") ?: "",

                        status =
                            document.getString("status") ?: ""

                    )

                    bookingList.add(booking)

                }

                bookings = bookingList

            }

    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Booking History")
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

        bottomBar = {
            BottomNavigationBar(navController)
        }

    ) { paddingValues ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
                .padding(paddingValues)
                .padding(16.dp),

            verticalArrangement = Arrangement.spacedBy(16.dp)

        ) {

            items(bookings) { booking ->

                Card(

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(18.dp),

                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )

                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        // 🔹 Worker Icon

                        Icon(
                            Icons.Default.Person,
                            contentDescription = null,
                            tint = Color(0xFF1E3A8A),
                            modifier = Modifier.size(40.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // 🔹 Worker Name

                        Text(
                            text = booking.workerName,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // 🔹 Service + Date

                        Text(
                            text = "Service: ${booking.service}"
                        )

                        Text(
                            text = "Date: ${booking.date}"
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // 🔹 Status Row

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            if (booking.status == "Completed") {

                                Icon(
                                    Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = Color(0xFF43A047)
                                )

                            } else {

                                Icon(
                                    Icons.Default.DateRange,
                                    contentDescription = null,
                                    tint = Color(0xFFFB8C00)
                                )

                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            // 🔹 Status Chip

                            Surface(

                                shape = RoundedCornerShape(50),

                                color =
                                    if (booking.status == "Completed")
                                        Color(0xFFE8F5E9)
                                    else
                                        Color(0xFFFFF3E0)

                            ) {

                                Text(

                                    text = booking.status,

                                    modifier = Modifier.padding(
                                        horizontal = 12.dp,
                                        vertical = 6.dp
                                    ),

                                    color =
                                        if (booking.status == "Completed")
                                            Color(0xFF43A047)
                                        else
                                            Color(0xFFFB8C00),

                                    fontWeight = FontWeight.Bold

                                )

                            }

                        }

                    }

                }

            }

            item {
                Spacer(modifier = Modifier.height(100.dp))
            }

        }

    }

}