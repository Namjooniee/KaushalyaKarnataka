package com.example.kaushalyakarnataka

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.*
import com.example.kaushalyakarnataka.screens.BookingHistoryScreen
import com.example.kaushalyakarnataka.screens.BookingScreen
import com.example.kaushalyakarnataka.screens.CustomerRegisterScreen
import com.example.kaushalyakarnataka.screens.ForgotPasswordScreen
import com.example.kaushalyakarnataka.screens.HomeScreen
import com.example.kaushalyakarnataka.screens.LoginScreen
import com.example.kaushalyakarnataka.screens.ProfileScreen
import com.example.kaushalyakarnataka.screens.RegisterChoiceScreen
import com.example.kaushalyakarnataka.screens.ReviewScreen
import com.example.kaushalyakarnataka.screens.SplashScreen
import com.example.kaushalyakarnataka.screens.WorkerProfileScreen
import com.example.kaushalyakarnataka.screens.WorkerRegisterScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = "splash"
            ) {

                // Login

                composable("login") {

                    LoginScreen(navController)

                }

                // Home

                composable("home") {

                    HomeScreen(navController)

                }

                // Profile

                composable("profile") {

                    ProfileScreen(navController)

                }

                // Register Choice

                composable("registerChoice") {

                    RegisterChoiceScreen(navController)

                }

                // Customer Register

                composable("customerRegister") {

                    CustomerRegisterScreen(navController)

                }

                // Worker Register

                composable("workerRegister") {

                    WorkerRegisterScreen(navController)

                }

                // Forgot Password

                composable("forgot") {

                    ForgotPasswordScreen(navController)

                }

                // Worker Profile

                composable(
                    "workerProfile/{name}/{skill}/{location}/{experience}/{rating}/{charge}/{isWorker}"
                ) { backStackEntry ->

                    WorkerProfileScreen(

                        name =
                            backStackEntry.arguments
                                ?.getString("name") ?: "",

                        skill =
                            backStackEntry.arguments
                                ?.getString("skill") ?: "",

                        location =
                            backStackEntry.arguments
                                ?.getString("location") ?: "",

                        experience =
                            backStackEntry.arguments
                                ?.getString("experience") ?: "",

                        rating =
                            backStackEntry.arguments
                                ?.getString("rating") ?: "",

                        charge =
                            backStackEntry.arguments
                                ?.getString("charge") ?: "",

                        isWorker =
                            backStackEntry.arguments
                                ?.getString("isWorker")
                                ?.toBoolean() ?: false,

                        navController = navController

                    )

                }

                // Review Screen

                composable(
                    route = "review/{workerName}"
                ) { backStackEntry ->

                    val workerName =
                        backStackEntry.arguments
                            ?.getString("workerName") ?: ""

                    ReviewScreen(

                        workerName = workerName,

                        navController = navController

                    )

                }

                // Booking Screen

                composable(
                    route = "booking/{workerName}"
                ) { backStackEntry ->

                    val workerName =
                        backStackEntry.arguments
                            ?.getString("workerName") ?: ""

                    BookingScreen(

                        workerName = workerName,

                        navController = navController

                    )

                }

                // Booking History

                composable("history") {

                    BookingHistoryScreen(navController)

                }

                // Splash Screen

                composable("splash") {

                    SplashScreen(navController)

                }

            }

        }

    }

}