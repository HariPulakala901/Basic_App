package com.example.project_a.Project_a

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.project_a.project_a.profilescreen

@Composable
fun appnavigation(modifier: Modifier = Modifier, authViewModel: AuthViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login", builder = {
        composable("login") {
            loginpage(modifier, navController, authViewModel)
        }
        composable("signup") {
            signuppage(modifier, navController, authViewModel)
        }
        composable("home") {
            homepage(modifier, navController, authViewModel)
        }
        composable("Home") {
            homescreen(modifier,navController, authViewModel)
        }
        composable("Profile") {
            profilescreen(modifier,navController, authViewModel)
        }
    })
}