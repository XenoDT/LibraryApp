package org.ies.libraryapp.screens
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import org.ies.libraryapp.R

@Composable
fun RegisterScreen(
    onRegistroOk: () -> Unit,
    onVolverALogin: () -> Unit
) {
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var repetir by remember { mutableStateOf("") }
    var verContrasena by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    val transformacion =
        if (verContrasena) VisualTransformation.None else PasswordVisualTransformation()

    val ojo: @Composable () -> Unit = {
        IconButton(onClick = { verContrasena = !verContrasena }) {
            Icon(
                imageVector = if (verContrasena) Icons.Filled.VisibilityOff
                else Icons.Filled.Visibility,
                contentDescription = "Mostrar u ocultar contraseña"
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo de la biblioteca",
            modifier = Modifier.size(150.dp)
        )
        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = usuario,
            onValueChange = { usuario = it; error = null },
            label = { Text("Usuario") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = contrasena,
            onValueChange = { contrasena = it; error = null },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = transformacion,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingIcon = ojo,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = repetir,
            onValueChange = { repetir = it; error = null },
            label = { Text("Repetir contraseña") },
            singleLine = true,
            visualTransformation = transformacion,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingIcon = ojo,
            modifier = Modifier.fillMaxWidth()
        )

        error?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = onVolverALogin,
                shape = RoundedCornerShape(50),
                modifier = Modifier.weight(1f)
            ) { Text("Login") }

            Button(
                onClick = {
                    error = when {
                        usuario.isBlank() || contrasena.isBlank() || repetir.isBlank() ->
                            "Rellena todos los campos"
                        contrasena.length < 6 ->
                            "La contraseña debe tener al menos 6 caracteres"
                        contrasena != repetir ->
                            "Las contraseñas no coinciden"
                        else -> null
                    }
                    if (error == null) {
                        // TODO: guardar el usuario en Room/Firebase en próximas entregas
                        onRegistroOk()
                    }
                },
                shape = RoundedCornerShape(50),
                modifier = Modifier.weight(1f)
            ) { Text("Registrar") }
        }
    }
}