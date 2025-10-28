package com.example.drivenext.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.drivenext.presentation.screens.AuthorizationScreen
import com.example.drivenext.presentation.screens.OnboardingScreen
import com.example.drivenext.presentation.screens.SplashScreen
import com.example.drivenext.presentation.screens.authorization.CongratsScreen
import com.example.drivenext.presentation.screens.authorization.LogInScreen
import com.example.drivenext.presentation.screens.authorization.SignUpScreen1
import com.example.drivenext.presentation.screens.authorization.SignUpScreen2
import com.example.drivenext.presentation.screens.authorization.SignUpScreen3

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "SplashScreen"
    ){
        //splash screen nav
        composable("SplashScreen") {
            SplashScreen (
                onSplashFinished = {
                    navController.navigate("OnboardingScreen"){
                        popUpTo("SplashScreen") { inclusive = true }
                    }
                }
            )
        }

        //auth screen nav
        composable("AuthorizationScreen"){
            AuthorizationScreen(
                navigateToLogIn = {
                    navController.navigate("LogInScreen") {
                        popUpTo("AuthorizationScreen") {inclusive = true}
                    }
                },
                navigateToSignUp = {
                    navController.navigate("SignUpScreen1") {
                        popUpTo("AuthorizationScreen") {inclusive = true}
                    }
                },
            )
        }

        //onboarding screen nav
        composable("OnboardingScreen"){
            OnboardingScreen(
                navigateToAuthorization = {
                    navController.navigate("AuthorizationScreen"){
                        popUpTo("OnboardingScreen") {inclusive = true}
                    }
                }
            )
        }

        //login screen nav
        composable("LogInScreen"){
            LogInScreen(
                navigateToSignUp = {
                    navController.navigate("SigUpScreen1")
                },
                navigateToMain = {
                    navController.navigate("AuthorizationScreen")
                },
            )
        }


        //signup1
        composable("SignUpScreen1") {
            SignUpScreen1(
                navigateToSignUp2 = {
                    navController.navigate("SignUpScreen2")
                },
                navigateBack = {
                    navController.navigate("AuthorizationScreen")
                },
            )
        }

        //signup2
        composable("SignUpScreen2"){
            SignUpScreen2(
                navigateToSignUp3 = {
                    navController.navigate("SignUpScreen3")
                },
                navigateBack = {
                    navController.navigate("SignUpScreen3")
                },
            )
        }

        //signup3
        composable("SignUpScreen3"){
            SignUpScreen3(
                navigateToCongratsScreen = {
                    navController.navigate("CongratsScreen")
                },
                navigateBack = {
                    navController.navigate("SignUpScreen2")
                },
            )
        }

        //congrats screen
        composable("CongratsScreen"){
            CongratsScreen(
                toNextScreen = {
                    navController.navigate("AuthorizationScreen")
                }
            )
        }
    }
}
