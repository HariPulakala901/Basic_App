package com.example.project_a.Project_a

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController


@Composable
fun settingsscreen(modifier: Modifier = Modifier,navController: NavController, authViewModel: AuthViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
//                brush = Brush.verticalGradient(
//                    listOf(
//                        MaterialTheme.colorScheme.primary,
//                        MaterialTheme.colorScheme.surface
//                    )
//                )
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFFF6A00),
                        Color(0xFFD7A078),
                        Color(0xFFFFFFFF)
                    )
                )
            ),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Welcome to Settings page", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)
    }
}