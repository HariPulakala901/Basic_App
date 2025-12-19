package com.example.project_a.Project_a

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.project_a.project_a.profilescreen

@Composable
fun homepage(modifier: Modifier = Modifier, navController: NavController, authViewModel: AuthViewModel) {

    val authState = authViewModel.authState.observeAsState()

    LaunchedEffect(authState.value) {
        when(authState.value) {
            is AuthState.Unauthenticated -> navController.navigate("login")
            else -> Unit
        }
    }

    val navitemlist = listOf(
        BottomNavItem("Home", Icons.Default.Home),
        BottomNavItem("Notifications", Icons.Default.Notifications),
        BottomNavItem("Settings", Icons.Default.Settings),
        BottomNavItem("Profile", Icons.Default.Person)
    )

    var selectedindex by remember { mutableIntStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar{
                navitemlist.forEachIndexed { index, BottomNavItem ->
                    NavigationBarItem(
                        selected = selectedindex == index,
                        onClick = {selectedindex = index},
                        icon = {Icon(imageVector = BottomNavItem.icon, contentDescription = "Icon")},
                        label = {Text(text = BottomNavItem.label)}
                    )
                }
            }
        }
        ) {innerPadding->
        contentscreen(
            modifier = modifier.padding(innerPadding),
            selectedindex = selectedindex,
            navController = navController,
            authViewModel = authViewModel
        )
    }
}


@Composable
fun contentscreen(
    modifier: Modifier = Modifier,
    selectedindex : Int,
    navController: NavController,
    authViewModel: AuthViewModel ) {
    when(selectedindex) {
        0-> homescreen(modifier, navController, authViewModel)
        1-> notificationsscreen(modifier, navController, authViewModel)
        2-> settingsscreen(modifier, navController, authViewModel)
        3-> profilescreen(modifier, navController, authViewModel)
    }
}

// ------------------------------
// Bottom Navigation Item Model
// ------------------------------
data class BottomNavItem(
    val label : String,
    val icon : ImageVector
)