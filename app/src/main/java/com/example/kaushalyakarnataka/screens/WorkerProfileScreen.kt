package com.example.kaushalyakarnataka.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kaushalyakarnataka.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkerProfileScreen(

    name: String,

    skill: String,

    location: String,

    experience: String,

    rating: String,

    charge: String,

    isWorker: Boolean,

    navController: NavController

)
{

    var isEditing by remember(isWorker) {
        mutableStateOf(false)
    }

    var workerSkill by remember {
        mutableStateOf(skill)
    }

    var workerLocation by remember {
        mutableStateOf(location)
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Worker Profile")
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

        }

    ) { paddingValues ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
                .padding(paddingValues),

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            // Blue Header

            item {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .background(Color(0xFF1E3A8A))
                )

            }

            // Profile Image

            item {

                Card(
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .offset(y = (-50).dp)
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.worker1),
                        contentDescription = null,
                        modifier = Modifier
                            .size(100.dp)
                            .padding(8.dp)
                    )

                }

            }

            // Name + Skill

            item {

                Text(
                    text = name,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                if (isEditing && isWorker) {

                    OutlinedTextField(
                        value = workerSkill,
                        onValueChange = {
                            workerSkill = it
                        },
                        label = {
                            Text("Skill")
                        }
                    )

                } else {

                    Text(
                        text = workerSkill,
                        color = Color(0xFF1E3A8A),
                        fontSize = 18.sp
                    )

                }

                Spacer(modifier = Modifier.height(16.dp))

            }

            // Service Charge Card

            item {

                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "SERVICE CHARGE",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )

                        Text(
                            text = charge,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1E3A8A)
                        )

                    }

                }

                Spacer(modifier = Modifier.height(20.dp))

            }

            // Experience + Rating

            item {

                Row(
                    horizontalArrangement = Arrangement.spacedBy(40.dp)
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "EXPERIENCE",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )

                        Text(
                            text = experience,
                            fontWeight = FontWeight.Bold
                        )

                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "RATING",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )

                        Text(
                            text = "⭐ $rating",
                            fontWeight = FontWeight.Bold
                        )

                    }

                }

                Spacer(modifier = Modifier.height(16.dp))

            }

            // Location

            item {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = Color.Gray
                    )

                    Spacer(modifier = Modifier.width(4.dp))

                    if (isEditing) {

                        OutlinedTextField(
                            value = workerLocation,
                            onValueChange = {
                                workerLocation = it
                            },
                            label = {
                                Text("Location")
                            }
                        )

                    } else {

                        Text(
                            text = workerLocation,
                            color = Color.Gray
                        )

                    }

                }

                Spacer(modifier = Modifier.height(24.dp))

            }

            // Buttons

            item {

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Button(
                        onClick = {
                            navController.navigate(
                                "booking/${name.replace(" ", "%20")}"
                            )
                        }
                    ) {
                        Text("Hire Worker")
                    }

                    OutlinedButton(
                        onClick = {
                            navController.navigate(
                                "review/${name.replace(" ", "%20")}"
                            )
                        }
                    ) {
                        Text("Rate Worker")
                    }

                }

                Spacer(modifier = Modifier.height(16.dp))

                if (isWorker) {
                    Button(

                        onClick = {

                            isEditing = !isEditing

                        }

                    ) {

                        Text(

                            if (isEditing)
                                "Save Changes"
                            else
                                "Edit Profile"

                        )

                    }
                }

                Spacer(modifier = Modifier.height(30.dp))

            }

            // Services Section

            item {

                Column(
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {

                    Text(
                        text = "Services Offered",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    when (skill) {

                        "Electrician" -> {

                            ServiceCard("House Wiring", "₹500")

                            ServiceCard("Fan Repair", "₹250")

                            ServiceCard("Switchboard Installation", "₹150")

                            ServiceCard("Inverter Setup", "₹1200")

                        }

                        "Plumber" -> {

                            ServiceCard("Pipe Repair", "₹300")

                            ServiceCard("Tap Installation", "₹200")

                            ServiceCard("Bathroom Fittings", "₹700")

                            ServiceCard("Water Tank Cleaning", "₹1000")

                        }

                        "Carpenter" -> {

                            ServiceCard("Furniture Repair", "₹600")

                            ServiceCard("Door Installation", "₹1200")

                            ServiceCard("Modular Kitchen Work", "₹2500")

                            ServiceCard("Cupboard Repair", "₹700")

                        }

                        "Painter" -> {

                            ServiceCard("Wall Painting", "₹1500")

                            ServiceCard("Texture Painting", "₹3000")

                            ServiceCard("Wood Painting", "₹1200")

                            ServiceCard("Exterior Painting", "₹5000")

                        }

                        "AC Technician" -> {

                            ServiceCard("AC Servicing", "₹800")

                            ServiceCard("Gas Refill", "₹1800")

                            ServiceCard("AC Installation", "₹2500")

                            ServiceCard("Cooling Repair", "₹1500")

                        }

                    }

                }

            }

            // Portfolio

            item {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Portfolio Gallery",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        Box(
                            modifier = Modifier
                                .size(140.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color.LightGray)
                        )

                        Box(
                            modifier = Modifier
                                .size(140.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color.LightGray),
                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                Icons.Default.Add,
                                contentDescription = null
                            )

                        }

                    }

                }

            }

            // Reviews

            item {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "User Reviews",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    ReviewCard(
                        "Karthik",
                        "⭐ 5.0",
                        "Best electrician in Bengaluru. Very fast!"
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    ReviewCard(
                        "Sneha",
                        "⭐ 4.8",
                        "Fixed my geyser quickly. Good price."
                    )

                }

            }

            item {
                Spacer(modifier = Modifier.height(100.dp))
            }

        }

    }

}

@Composable
fun ServiceCard(service: String, price: String) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(14.dp)
    ) {

        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(service)

            Text(
                text = price,
                color = Color(0xFF1E3A8A),
                fontWeight = FontWeight.Bold
            )

        }

    }

}

@Composable
fun ReviewCard(
    name: String,
    rating: String,
    review: String
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = name,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = rating,
                color = Color(0xFFFFB300)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = review,
                color = Color.Gray
            )

        }

    }

}