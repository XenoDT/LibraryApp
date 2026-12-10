package org.ies.libraryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Devices.PIXEL_8
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.ies.libraryapp.screens.LoginScreen
import org.ies.libraryapp.screens.RegisterScreen
import org.ies.libraryapp.ui.theme.LibraryAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LibraryAppTheme {
                Greeting()
            }
        }
    }
}

@Composable
fun Greeting() {
    Surface(modifier = Modifier.fillMaxSize()) {
        val nav = rememberNavController()

        NavHost(navController = nav, startDestination = "login") {
            composable("login") {
                LoginScreen(
                    onLoginOk = {
                        nav.navigate("inicio") {
                            popUpTo("login") { inclusive = true }
                        }
                    },
                    onIrARegistro = { nav.navigate("registro") }
                )
            }
            composable("registro") {
                RegisterScreen(
                    onRegistroOk = { nav.popBackStack() },
                    onVolverALogin = { nav.popBackStack() }
                )
            }
            composable("inicio") {
                // Pantalla provisional hasta la siguiente entrega
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Inicio")
                }
            }
        }
    }
}


@Preview(
    showBackground = true,
    device = PIXEL_8,
    showSystemUi = true
    )
@Composable
fun GreetingPreview() {
    LibraryAppTheme {
        Greeting()
    }
}