package adel.mendez.practicaautenticacionmendezadel

import adel.mendez.practicaautenticacionmendezadel.presentation.HomeScreen
import adel.mendez.practicaautenticacionmendezadel.presentation.InitialScreen
import adel.mendez.practicaautenticacionmendezadel.presentation.LoginScreen
import adel.mendez.practicaautenticacionmendezadel.presentation.SignUpScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth

@Composable
fun NavigationWrapper(navHostController: NavHostController, auth: FirebaseAuth) {

    NavHost(navController = navHostController, startDestination = "home") {
        composable("initial") {
            InitialScreen(navigateToLogin = { navHostController.navigate("login") },
                navigateToSignUp = { navHostController.navigate("signUp") })
        }
        composable("login") {
            LoginScreen(auth){
                navHostController.navigate("home")
            }
        }
        composable("signUp") {
            SignUpScreen(auth)
        }
        composable("home"){
            HomeScreen()
        }
    }
}