package com.example.project_a.Project_a

import android.app.Activity
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lint.kotlin.metadata.Visibility
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.project_a.R
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.SignInButton
import com.google.firebase.Firebase
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.OAuthProvider
import com.google.firebase.auth.auth
import kotlin.contracts.contract

@Composable
fun loginpage(modifier: Modifier = Modifier, navController: NavController, authViewModel: AuthViewModel) {

    var email by remember { mutableStateOf("") }

    var password by remember { mutableStateOf("") }

    val githubProvider = OAuthProvider.newBuilder("github.com")

    val context = LocalContext.current

    val googleSignInOptions = remember {
        GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken("757815474402-tfmrlo57t48jl9lq0rdjlub4h6bmufc9.apps.googleusercontent.com")
            .requestEmail()
            .build()
    }

    val googleSignInClient = remember {
        GoogleSignIn.getClient(context, googleSignInOptions)
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) {result->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.result
            val credential = GoogleAuthProvider.getCredential(account.idToken, null)
            Firebase.auth.signInWithCredential(credential)
                .addOnCompleteListener { task ->
                    if(task.isSuccessful) {
                        Toast.makeText(context, "Google Sign-in Successful", Toast.LENGTH_SHORT).show()
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                    else{
                        Toast.makeText(context, "Google Sign-in Failed", Toast.LENGTH_SHORT).show()
                    }
                }
        }catch (e: Exception) {
            Toast.makeText(context, "Google Sign-in Failed: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    val authState = authViewModel.authState.observeAsState()

    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.one))

    var passwordVisible by remember { mutableStateOf(false) }

    var visible by remember { mutableStateOf(false) }

    val progress by animateLottieCompositionAsState(
        isPlaying = true,
        composition = composition,
        iterations = LottieConstants.IterateForever,
        speed = 0.7f
    )

    LaunchedEffect(authState.value) {
        when(authState.value) {
            is AuthState.Authenticated -> navController.navigate("home")
            is AuthState.Error -> Toast.makeText(context,
                (authState.value as AuthState.Error).message, Toast.LENGTH_SHORT).show()
            else -> Unit
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LottieAnimation(
            modifier = Modifier
                .size(300.dp)
                .align(Alignment.CenterHorizontally),
            composition = composition,
            progress = {progress}
        )

        Text(text = "Welcome Back!", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {email = it},
            label = {Text(text = "Email")},
            modifier = Modifier.fillMaxWidth().padding(horizontal = 40.dp),
            leadingIcon ={
                Icon(Icons.Rounded.AccountCircle, contentDescription = "")
            },
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {password = it},
            label = {Text(text = "Password")},
            modifier = Modifier.fillMaxWidth().padding(horizontal = 40.dp),
            leadingIcon ={
                Icon(Icons.Rounded.Lock, contentDescription = "")
            },
            shape = RoundedCornerShape(16.dp),
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (passwordVisible)
                    Icons.Filled.Visibility
                else
                    Icons.Filled.VisibilityOff

                Icon(
                    imageVector = image,
                    contentDescription = "",
                    modifier = Modifier.clickable{passwordVisible = !passwordVisible}
                )
            }
        )

        Spacer(modifier = Modifier.height(16.dp))


        ElevatedButton(
            onClick = {authViewModel.login(email, password)},
            modifier = Modifier.fillMaxWidth().padding(horizontal = 95.dp),
            enabled = authState.value != AuthState.Loading,
            elevation = ButtonDefaults.elevatedButtonElevation(
                defaultElevation =10.dp,
                pressedElevation = 20.dp,
                disabledElevation = 0.dp
            )
        ) {
            Text(text = "Login")
        }

//        AndroidView(modifier = Modifier.fillMaxWidth().height(48.dp),
//            factory = {context ->
//                SignInButton(context).apply {
//                    setSize(SignInButton.SIZE_WIDE)
//                    setOnClickListener {
//                        val signInIntent = googleSignInClient.signInIntent
//                        launcher.launch(signInIntent)
//                    }
//                }
//            }
//        )

        Spacer(modifier = Modifier.height(16.dp))

//        ElevatedButton(
//            onClick = {
//                val signInIntent = googleSignInClient.signInIntent
//                launcher.launch(signInIntent)
//            },
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(horizontal = 100.dp),
//            shape = RoundedCornerShape(20.dp),
////            colors = ButtonDefaults.elevatedButtonColors(
////                containerColor = androidx.compose.ui.graphics.Color.Gray,
////                contentColor = androidx.compose.ui.graphics.Color.Blue
////            ),
//            elevation = ButtonDefaults.elevatedButtonElevation(
//                defaultElevation =10.dp,
//                pressedElevation = 20.dp,
//                disabledElevation = 0.dp
//            )
//        ) {
//            Icon(
//                painter = androidx.compose.ui.res.painterResource(
//                    id = R.drawable.googlelogo
//                ),
//                contentDescription = "Google",
//                modifier = Modifier.size(22.dp)
//            )
//
//            Spacer(modifier = Modifier.width(12.dp))
//
//            Text(
//                text = "Sign-in with Google",
//                fontSize = 14.sp,
//                fontWeight = FontWeight.Medium
//            )
//        }


//        ElevatedButton(
//            onClick = {
//                val signInIntent = googleSignInClient.signInIntent
//                launcher.launch(signInIntent)
//            },
//            modifier = Modifier
//                .size(56.dp), // circular button
//            shape = RoundedCornerShape(50),
//            elevation = ButtonDefaults.elevatedButtonElevation(
//                defaultElevation = 10.dp
//            )
//        ) {
//            Icon(
//                painter = androidx.compose.ui.res.painterResource(
//                    id = R.drawable.googlelogo
//                ),
//                contentDescription = "Sign in with Google",
//                modifier = Modifier.size(24.dp)
//            )
//        }

        Row(modifier = Modifier
            .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Image(
                painter = painterResource(id = R.drawable.googlelogo),
                contentDescription = "Google Sign In",
                modifier = Modifier
                    .size(56.dp)
                    .clickable {
                        val signInIntent = googleSignInClient.signInIntent
                        launcher.launch(signInIntent)
                    },
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.width(16.dp))

            Image(
                painter = painterResource(id = R.drawable.githublogo),
                contentDescription = "GitHub Sign In",
                modifier = Modifier
                    .size(68.dp)
                    .clickable {
                        Firebase.auth
                            .startActivityForSignInWithProvider(
                                context as Activity,
                                githubProvider.build()
                            )
                            .addOnSuccessListener {
                                Toast.makeText(context, "GitHub Sign-in Successful", Toast.LENGTH_SHORT).show()
                                navController.navigate("home") {
                                    popUpTo("login") { inclusive = true }
                                }
                            }
                            .addOnFailureListener { e ->
                                Toast.makeText(
                                    context,
                                    "GitHub Sign-in Failed: ${e.message}",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                    },
                contentScale = ContentScale.Fit
            )
        }


//        Spacer(modifier = Modifier.height(16.dp))

        TextButton(
            onClick = {navController.navigate("signup")}
        ) {
            Text(text = "Don't have account? Sign up")
        }
    }
}