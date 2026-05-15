package com.example.kaushalyakarnataka.components

import android.R.attr.rating
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController

@Composable
fun WorkerCard(
    name: String,
    skill: String,
    location: String,
    image: Int,
    experience: String,
    rating: String,
    charge: String,

    navController: NavController
) {

    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {

        Row(
            modifier = Modifier.padding(12.dp)
        ) {

            // 🔹 Worker Image
            Image(
                painter = painterResource(id = image),
                contentDescription = null,
                modifier = Modifier
                    .size(60.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                // 🔹 Name
                Text(
                    text = name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )

                // 🔹 Skill
                Text(
                    text = skill,
                    color = Color(0xFF1E3A8A)
                )

                // 🔹 Location
                Text(
                    text = location,
                    fontSize = 12.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(4.dp))

                // 🔹 Rating + Price
                Text(
                    text = "⭐ 4.8   ₹300 - ₹500",
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                // 🔹 Service Tags
                Row {
                    AssistChip(
                        onClick = {},
                        label = { Text("Service 1") }
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    AssistChip(
                        onClick = {},
                        label = { Text("Service 2") }
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // 🔹 Buttons
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    OutlinedButton(
                        onClick = {
                            navController.navigate(

                                "workerProfile/" +

                                        "${name}/" +

                                        "${skill}/" +

                                        "${location}/" +

                                        "${experience}/" +

                                        "${rating}/" +

                                        "${charge}/false"

                                            .replace(" ", "%20")

                            )
                        }
                    ) {
                        Text("View Profile")
                    }

                    Button(
                        onClick = { }
                    ) {
                        Text("Hire")
                    }

                }

            }

        }

    }

}