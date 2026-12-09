package com.example.seatbookingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.seatbookingapp.ui.theme.SeatBookingAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            SeatBookingAppTheme {

                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "seatBooking",
                    modifier = Modifier.fillMaxSize()
                ) {

                    composable("seatBooking") {

                        SeatBookingScreen(
                            onNavigateToEmployee = {
                                navController.navigate("employeeInfo")
                            },
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    composable("employeeInfo") {

                        EmployeeInfoScreen(
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}