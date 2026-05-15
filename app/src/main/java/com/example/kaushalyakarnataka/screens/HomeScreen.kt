package com.example.kaushalyakarnataka.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kaushalyakarnataka.R
import com.example.kaushalyakarnataka.components.WorkerCard

data class Worker(
    val name: String,
    val skill: String,
    val location: String,
    val image: Int,
    val experience: String,
    val rating: String,
    val charge: String

)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {

    var searchText by remember { mutableStateOf("") }

    var selectedFilter by remember { mutableStateOf("All") }

    var selectedCity by remember { mutableStateOf("All Cities") }

    var expanded by remember { mutableStateOf(false) }

    val workers = listOf(

        Worker(
            "Ramesh Kumar",
            "Electrician",
            "Malleshwaram, Bengaluru",
            R.drawable.worker1,
            "8 Years",
            "4.9",
            "₹400 - ₹700"
        ),

        Worker(
            "Manjunatha Gowda",
            "Plumber",
            "Hebbal, Bengaluru",
            R.drawable.worker2,
            "5 Years",
            "4.7",
            "₹300 - ₹500"
        ),

        Worker(
            "Suresh P",
            "Carpenter",
            "Mysuru",
            R.drawable.worker3,
            "10 Years",
            "4.8",
            "₹600 - ₹900"
        ),

        Worker(
            "Appu",
            "Painter",
            "Hubballi",
            R.drawable.worker1,
            "4 Years",
            "4.5",
            "₹250 - ₹450"
        ),

        Worker(
            "Ravi Shetty",
            "AC Technician",
            "Tumakuru",
            R.drawable.worker2,
            "7 Years",
            "4.8",
            "₹700 - ₹1200"
        ),

        Worker(
            "Shiva",
            "Painter",
            "Bengaluru",
            R.drawable.worker3,
            "6 Years",
            "4.6",
            "₹350 - ₹550"
        ),

        Worker(
            "Kiran",
            "Plumber",
            "Mandya",
            R.drawable.worker1,
            "3 Years",
            "4.4",
            "₹250 - ₹400"
        ),

        Worker(
            "Arjun",
            "Carpenter",
            "Mysuru",
            R.drawable.worker2,
            "9 Years",
            "4.9",
            "₹800 - ₹1300"
        ),

        Worker(
            "Santosh",
            "Electrician",
            "Belagavi",
            R.drawable.worker3,
            "11 Years",
            "5.0",
            "₹500 - ₹900"
        ),

        Worker(
            "Mahesh",
            "Painter",
            "Shivamogga",
            R.drawable.worker1,
            "5 Years",
            "4.6",
            "₹300 - ₹500"
        )

    )

    val filteredWorkers = workers.filter {

        (selectedFilter == "All" || it.skill == selectedFilter) &&

                (
                        selectedCity == "All Cities" ||
                                it.location.contains(selectedCity, ignoreCase = true)
                        ) &&

                (

                        it.name.contains(searchText, ignoreCase = true) ||

                                it.skill.contains(searchText, ignoreCase = true) ||

                                it.location.contains(searchText, ignoreCase = true)

                        )

    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text("Kaushalya Karnataka")
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1E3A8A),
                    titleContentColor = Color.White
                )

            )

        },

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

            verticalArrangement = Arrangement.spacedBy(12.dp)

        ) {

            // Welcome Text

            item {

                Text(
                    text = "WELCOME BACK!",
                    fontSize = 12.sp,
                    color = Color.Gray
                )

            }

            // Search Bar

            item {

                Card(
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {

                    OutlinedTextField(

                        value = searchText,

                        onValueChange = {
                            searchText = it
                        },

                        placeholder = {
                            Text("Search workers or skills")
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp)

                    )

                }

            }

            // City Dropdown

            item {

                ExposedDropdownMenuBox(

                    expanded = expanded,

                    onExpandedChange = {
                        expanded = !expanded
                    }

                ) {

                    OutlinedTextField(

                        value = selectedCity,

                        onValueChange = {},

                        readOnly = true,

                        label = {
                            Text("Select City")
                        },

                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                        },

                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()

                    )

                    ExposedDropdownMenu(

                        expanded = expanded,

                        onDismissRequest = {
                            expanded = false
                        }

                    ) {

                        val cities = listOf(
                            "All Cities",
                            "Bengaluru",
                            "Mysuru",
                            "Hubballi",
                            "Tumakuru",
                            "Mandya",
                            "Belagavi",
                            "Shivamogga"
                        )

                        cities.forEach { city ->

                            DropdownMenuItem(

                                text = {
                                    Text(city)
                                },

                                onClick = {

                                    selectedCity = city

                                    expanded = false

                                }

                            )

                        }

                    }

                }

            }

            // Filter Chips

            item {

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    item {

                        FilterChip(
                            "All",
                            selectedFilter == "All"
                        ) {
                            selectedFilter = "All"
                        }

                    }

                    item {

                        FilterChip(
                            "Electrician",
                            selectedFilter == "Electrician"
                        ) {
                            selectedFilter = "Electrician"
                        }

                    }

                    item {

                        FilterChip(
                            "Plumber",
                            selectedFilter == "Plumber"
                        ) {
                            selectedFilter = "Plumber"
                        }

                    }

                    item {

                        FilterChip(
                            "Carpenter",
                            selectedFilter == "Carpenter"
                        ) {
                            selectedFilter = "Carpenter"
                        }

                    }

                    item {

                        FilterChip(
                            "Painter",
                            selectedFilter == "Painter"
                        ) {
                            selectedFilter = "Painter"
                        }

                    }

                    item {

                        FilterChip(
                            "AC Technician",
                            selectedFilter == "AC Technician"
                        ) {
                            selectedFilter = "AC Technician"
                        }

                    }

                }

            }

            // Worker Cards

            items(filteredWorkers) { worker ->

                WorkerCard(

                    name = worker.name,

                    skill = worker.skill,

                    location = worker.location,

                    image = worker.image,

                    experience = worker.experience,

                    rating = worker.rating,

                    charge = worker.charge,

                    navController = navController

                )

            }

            // Bottom Space

            item {

                Spacer(modifier = Modifier.height(80.dp))

            }

        }

    }

}

@Composable
fun FilterChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Button(

        onClick = onClick,

        shape = RoundedCornerShape(50),

        colors = ButtonDefaults.buttonColors(

            containerColor = if (selected)
                Color(0xFF1E3A8A)
            else
                Color.LightGray

        )

    ) {

        Text(text)

    }

}