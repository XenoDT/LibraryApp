package org.ies.libraryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.ies.libraryapp.ui.theme.LibraryAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LibraryAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting() {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var userPasstext by remember { mutableStateOf(false) }
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row() {
                Icon(
                    imageVector = Icons.Rounded.Star,
                    contentDescription = "Estrella",
                    tint = DBlue,
                    modifier = Modifier.size(100.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(modifier = Modifier) {
                TextField(
                    value = username,
                    onValueChange = { newUsername -> username = newUsername },
                    label = {
                        Icon(
                            imageVector = Icons.Rounded.Person,
                            contentDescription = "User"
                        )
                    },
                    placeholder = {
                        Text("Username")
                    },
                    singleLine = true

                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row() {
                TextField(
                    value = password,
                    onValueChange = { newPassword -> password = newPassword },
                    label = {
                        Icon(
                            imageVector = Icons.Rounded.Key,
                            contentDescription = "Password",
                            Modifier.weight(1f)
                        )

                    },
                    placeholder = {
                        Text("Password")
                    },
                    singleLine = true,
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(imageVector = image, contentDescription = null)
                        }
                    }
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row() {
                Button(onClick = {}) {
                    Text("Cancelar")
                }
                Spacer(modifier = Modifier.width(20.dp))
                if (username.length >= 1 && password.length == 8){
                    userPasstext = true
                }
                Button(onClick = {}, enabled = userPasstext ) {
                    Text("Aceptar")
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row() {
                Button(onClick = {}, Modifier) {
                    Text("Register")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LibraryAppTheme {
        Greeting("Android")
    }
}