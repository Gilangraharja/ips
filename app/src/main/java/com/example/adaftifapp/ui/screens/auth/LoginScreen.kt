package com.example.adaftifapp.ui.screens.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.adaftifapp.ui.navigation.Screen

@Composable
fun LoginScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Smart IPS Learning")
        Button(onClick = {
            navController.navigate(Screen.StudentDashboard.route) {
                popUpTo(Screen.Login.route) { inclusive = true }
            }
        }) {
            Text("Student Login")
        }
        Button(onClick = {
            navController.navigate(Screen.TeacherDashboard.route) {
                popUpTo(Screen.Login.route) { inclusive = true }
            }
        }) {
            Text("Teacher Login")
        }
    }
}

