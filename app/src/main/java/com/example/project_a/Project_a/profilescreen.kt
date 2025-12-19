package com.example.project_a.project_a

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.project_a.Project_a.AuthViewModel
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.Firebase
import com.google.firebase.auth.auth


@Composable
fun profilescreen(modifier: Modifier = Modifier,navController: NavController, authViewModel: AuthViewModel) {

    val context = LocalContext.current

    val webClientId = "757815474402-tfmrlo57t48jl9lq0rdjlub4h6bmufc9.apps.googleusercontent.com"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.surface
                    )
                )
            ),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Welcome to Profile page", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)

        Spacer(modifier = Modifier.height(100.dp))

        ElevatedButton(
            onClick = {
                signout(context, webClientId) {
                    Toast.makeText(context, "log out Successful", Toast.LENGTH_SHORT).show()
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 100.dp),
            elevation = ButtonDefaults.elevatedButtonElevation(
                defaultElevation = 10.dp,
                pressedElevation = 20.dp,
                disabledElevation = 0.dp
            )
        ) {
            Text(text = "Sign Out")
        }
    }
}


fun signout(context: Context, webClientId: String, onComplete:()-> Unit) {
    Firebase.auth.signOut()

    val googleSignInOptions = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
        .requestIdToken(webClientId)
        .requestEmail()
        .build()

    val googlSignInClient = GoogleSignIn.getClient(context, googleSignInOptions)
    googlSignInClient.signOut().addOnCompleteListener {
        onComplete()
    }
}



//@Composable
//fun profilescreen(
//    modifier: Modifier = Modifier,
//    navController: NavController,
//    authViewModel: AuthViewModel
//) {
//    val context = LocalContext.current
//    val profileViewModel = remember { ProfileViewModel() }
//
//    var imageUri by remember { mutableStateOf<Uri?>(null) }
//    var savedImageUrl by remember { mutableStateOf<String?>(null) }
//
//    // Load saved image on screen start
//    LaunchedEffect(Unit) {
//        profileViewModel.getProfileImage {
//            savedImageUrl = it
//        }
//    }
//
//    val launcher = rememberLauncherForActivityResult(
//        contract = ActivityResultContracts.GetContent()
//    ) { uri ->
//        uri?.let {
//            imageUri = it
//            profileViewModel.uploadProfileImage(it) { url ->
//                savedImageUrl = url
//                Toast.makeText(context, "Profile updated!", Toast.LENGTH_SHORT).show()
//            }
//        }
//    }
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(top = 80.dp),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//
//        Box(
//            modifier = Modifier
//                .size(150.dp)
//                .clip(CircleShape)
//                .clickable { launcher.launch("image/*") }
//        ) {
//            when {
//                imageUri != null ->
//                    Image(
//                        painter = rememberAsyncImagePainter(imageUri),
//                        contentDescription = null,
//                        modifier = Modifier.fillMaxSize(),
//                        contentScale = ContentScale.Crop
//                    )
//
//                savedImageUrl != null && savedImageUrl!!.isNotEmpty() ->
//                    Image(
//                        painter = rememberAsyncImagePainter(savedImageUrl),
//                        contentDescription = null,
//                        modifier = Modifier.fillMaxSize(),
//                        contentScale = ContentScale.Crop
//                    )
//
//                else ->
//                    Icon(
//                        Icons.Default.Person,
//                        contentDescription = null,
//                        modifier = Modifier.fillMaxSize().padding(28.dp)
//                    )
//            }
//        }
//
//        Spacer(Modifier.height(40.dp))
//
//        ElevatedButton(
//            onClick = { authViewModel.signout() },
//            modifier = Modifier.padding(horizontal = 100.dp)
//        ) {
//            Text("Sign Out")
//        }
//    }
//}