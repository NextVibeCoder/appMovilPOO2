package com.example.apptarea.ui.theme.screen
import android.R
import android.R.attr.label
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.colorspace.Rgb
import androidx.compose.ui.unit.dp
import androidx.core.text.isDigitsOnly
import kotlinx.coroutines.launch


@Composable
fun Formulario(){
    var nombre by remember { mutableStateOf(value = "") }
    var telefono by remember { mutableStateOf(value = "") }
    var direccion by remember { mutableStateOf(value = "") }
    var producto by remember { mutableStateOf(value = "") }
    var cantidad by remember { mutableStateOf(value = "") }
    var notas by remember { mutableStateOf(value = "") }
    var cargando by remember { mutableStateOf(false) }


    var snackbarHostState = remember { SnackbarHostState() }
    var scope = rememberCoroutineScope()

    val nombreError = nombre.length < 3
    val telefonoError = telefono.length != 8 || !telefono.isDigitsOnly()
    val direccionError = direccion.isBlank()
    val productoError = producto.isBlank()
    val cantidadError = (cantidad.toIntOrNull() ?: 0) < 1

    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding).padding(16.dp)
        ) {
            Text("Formulario de pedidos", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                isError = nombreError
            )
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = telefono,
                onValueChange = { telefono = it },
                label = { Text("Teléfono") },
                isError = telefonoError
            )
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = direccion,
                onValueChange = { direccion = it },
                label = { Text("Dirección") },
                isError = direccionError
            )
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = producto,
                onValueChange = { producto = it },
                label = { Text("Producto") },
                isError = productoError
            )
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = cantidad,
                onValueChange = { cantidad = it },
                label = { Text("Cantidad") },
                isError = cantidadError
            )
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = notas,
                onValueChange = { notas = it },
                label = { Text("Notas") },
                isError = false
            )
            Spacer(modifier = Modifier.height(20.dp))
            if (cargando)
            {
                CircularProgressIndicator(color = Color(255,92,0))
            }
            Button(colors = ButtonDefaults.buttonColors(
                containerColor = Color(255,92,0)
            ), onClick = {
                if (nombreError) {
                    scope.launch {
                        snackbarHostState.showSnackbar( message = "El nombre debe tener minimo 3 caracteres")
                    }
                } else if (telefonoError) {
                    scope.launch {
                        snackbarHostState.showSnackbar( message = "El telefono debe tener 8 dígitos numericos")
                    }
                } else if (direccionError) {
                    scope.launch {
                        snackbarHostState.showSnackbar( message = "La direccion no puede estar vacia")
                    }
                } else if (productoError) {
                    scope.launch {
                        snackbarHostState.showSnackbar( message = "El producto no puede estar vacio" )
                    }
                } else if (cantidadError) {
                    scope.launch {
                        snackbarHostState.showSnackbar( message = "La cantidad debe ser positivo")
                    }
                } else {
                    scope.launch {
                        cargando = true
                        var segundos = (2..4).random()
                        kotlinx.coroutines.delay(segundos * 1000L)
                        snackbarHostState.showSnackbar(message = "Pedido confirmado, iniciando preparacion.")

                        segundos = (5..10).random()
                        kotlinx.coroutines.delay(segundos * 1000L)
                        snackbarHostState.showSnackbar(message = "Pedido cocinado, enviando a su domicilo...")

                        segundos = (4..8).random()
                        kotlinx.coroutines.delay(segundos * 1000L)
                        snackbarHostState.showSnackbar(message = "Pedido entregado y realizado correcatmente")

                        cargando = false
                    }
                }
            }) {
                Text("Realizar pedido")
            }
        }
    }
}

