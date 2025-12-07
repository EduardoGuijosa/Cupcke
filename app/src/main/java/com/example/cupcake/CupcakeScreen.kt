/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.cupcake
// Archivo principal de la app Cupcake

import android.content.Context // Para acceder al contexto de Android
import android.content.Intent // Para crear intents, por ejemplo compartir pedidos
import androidx.annotation.StringRes // Para indicar que un parámetro es un recurso de string
import androidx.compose.foundation.layout.fillMaxHeight // Modifier para ocupar toda la altura
import androidx.compose.foundation.layout.fillMaxSize // Modifier para ocupar todo el espacio
import androidx.compose.foundation.layout.padding // Modifier para padding
import androidx.compose.foundation.rememberScrollState // Para estado de scroll
import androidx.compose.foundation.verticalScroll // Para scroll vertical
import androidx.compose.material.icons.Icons // Iconos de Material
import androidx.compose.material.icons.filled.ArrowBack // Icono de flecha atrás
import androidx.compose.material3.Icon // Composable para mostrar iconos
import androidx.compose.material3.IconButton // Composable para botón de icono
import androidx.compose.material3.MaterialTheme // Tema Material3
import androidx.compose.material3.Scaffold // Layout principal con topBar, content, etc.
import androidx.compose.material3.Text // Composable de texto
import androidx.compose.material3.TopAppBar // Barra superior
import androidx.compose.material3.TopAppBarDefaults // Para colores y estilos de TopAppBar
import androidx.compose.runtime.Composable // Función composable
import androidx.compose.runtime.collectAsState // Para convertir Flow a State en Compose
import androidx.compose.runtime.getValue // Delegado para obtener valor de State
import androidx.compose.ui.Modifier // Modificador de UI
import androidx.compose.ui.platform.LocalContext // Para acceder al contexto actual
import androidx.compose.ui.res.dimensionResource // Para usar dimensiones definidas en XML
import androidx.compose.ui.res.stringResource // Para usar recursos de string
import androidx.lifecycle.viewmodel.compose.viewModel // Para obtener ViewModel
import androidx.navigation.NavHostController // Controlador de navegación
import androidx.navigation.compose.NavHost // Host de navegación
import androidx.navigation.compose.composable // Función para definir rutas
import androidx.navigation.compose.currentBackStackEntryAsState // Estado actual del backstack
import androidx.navigation.compose.rememberNavController // Recordar NavController
import com.example.cupcake.data.DataSource // Fuente de datos (sabores, cantidades)
import com.example.cupcake.data.OrderUiState // Estado del pedido
import com.example.cupcake.ui.OrderSummaryScreen // Pantalla de resumen
import com.example.cupcake.ui.OrderViewModel // ViewModel para manejar estado
import com.example.cupcake.ui.SelectOptionScreen // Pantalla de selección de opciones
import com.example.cupcake.ui.StartOrderScreen // Pantalla de inicio para cantidad

/**
 * Enum que representa las pantallas de la app
 */
enum class CupcakeScreen(@StringRes val title: Int) {
    //Start: Selecciona la cantidad de magdalenas optando por uno de los tres botones.
    //Flavor: Selecciona el sabor a partir de una lista de opciones.
    //Pickup: Selecciona la fecha de retiro a partir de una lista de opciones.
    //Summary: Revisa las selecciones y envía o cancela el pedido.
    Start(title = R.string.app_name), // Pantalla de inicio
    Flavor(title = R.string.choose_flavor), // Pantalla de selección de sabor
    Pickup(title = R.string.choose_pickup_date), // Pantalla de selección de fecha
    Summary(title = R.string.order_summary) // Pantalla de resumen
}

/**
 * Composable que muestra la TopAppBar y un botón de regresar si la navegación hacia atrás es posible
 */
@Composable
fun CupcakeAppBar(
    currentScreen: CupcakeScreen, // Pantalla actual
    canNavigateBack: Boolean, // Indica si se puede navegar atrás
    navigateUp: () -> Unit, // Lambda para navegar atrás
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(stringResource(currentScreen.title)) }, // Título de la pantalla
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer // Color de fondo de la top bar
        ),
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) { // Botón de regresar
                    Icon(
                        imageVector = Icons.Filled.ArrowBack, // Icono de flecha atrás
                        contentDescription = stringResource(R.string.back_button) // Descripción accesible
                    )
                }
            }
        }
    )
}

/**
 * Composable principal de la app que maneja la navegación y la UI
 */
@Composable
fun CupcakeApp(
    viewModel: OrderViewModel = viewModel(), // ViewModel para manejar estado del pedido
    navController: NavHostController = rememberNavController() // Controlador de navegación
) {
    // Obtiene el entry actual del backstack
    val backStackEntry by navController.currentBackStackEntryAsState()
    // Obtiene la pantalla actual basado en la ruta del backstack
    val currentScreen = CupcakeScreen.valueOf(
        backStackEntry?.destination?.route ?: CupcakeScreen.Start.name
    )

    Scaffold(
        topBar = {
            CupcakeAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null, // Permite botón de back si hay pantalla anterior
                navigateUp = { navController.navigateUp() } // Lambda para navegar atrás
            )
        }
    ) { innerPadding ->
        val uiState by viewModel.uiState.collectAsState() // Convierte el StateFlow del ViewModel a State

        NavHost(
            navController = navController,
            startDestination = CupcakeScreen.Start.name, // Pantalla inicial
            modifier = Modifier
                .fillMaxSize() // Ocupa todo el espacio
                .verticalScroll(rememberScrollState()) // Permite scroll vertical
                .padding(innerPadding) // Padding interno de Scaffold
        ) {
            // Ruta Start: Selección de cantidad
            composable(route = CupcakeScreen.Start.name) {
                StartOrderScreen(
                    quantityOptions = DataSource.quantityOptions, // Opciones de cantidad
                    onNextButtonClicked = {
                        viewModel.setQuantity(it) // Actualiza la cantidad en ViewModel
                        navController.navigate(CupcakeScreen.Flavor.name) // Navega a pantalla de sabor
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(dimensionResource(R.dimen.padding_medium))
                )
            }
            // Ruta Flavor: Selección de sabor
            composable(route = CupcakeScreen.Flavor.name) {
                val context = LocalContext.current
                SelectOptionScreen(
                    subtotal = uiState.price, // Muestra precio subtotal
                    onNextButtonClicked = { navController.navigate(CupcakeScreen.Pickup.name) }, // Ir a pickup
                    onCancelButtonClicked = {
                        cancelOrderAndNavigateToStart(viewModel, navController) // Cancelar pedido
                    },
                    options = DataSource.flavors.map { id -> context.resources.getString(id) }, // Lista de sabores
                    onSelectionChanged = { viewModel.setFlavor(it) }, // Actualiza sabor seleccionado
                    modifier = Modifier.fillMaxHeight()
                )
            }
            // Ruta Pickup: Selección de fecha
            composable(route = CupcakeScreen.Pickup.name) {
                SelectOptionScreen(
                    subtotal = uiState.price, // Precio subtotal
                    onNextButtonClicked = { navController.navigate(CupcakeScreen.Summary.name) }, // Ir a resumen
                    onCancelButtonClicked = {
                        cancelOrderAndNavigateToStart(viewModel, navController) // Cancelar pedido
                    },
                    options = uiState.pickupOptions, // Opciones de fechas disponibles
                    onSelectionChanged = { viewModel.setDate(it) }, // Actualiza fecha en ViewModel
                    modifier = Modifier.fillMaxHeight()
                )
            }
            // Ruta Summary: Resumen del pedido
            composable(route = CupcakeScreen.Summary.name) {
                val context = LocalContext.current
                OrderSummaryScreen(
                    orderUiState = uiState, // Estado actual del pedido
                    onCancelButtonClicked = {
                        cancelOrderAndNavigateToStart(viewModel, navController) // Cancelar pedido
                    },
                    onSendButtonClicked = { subject: String, summary: String ->
                        shareOrder(context, subject = subject, summary = summary) // Compartir pedido
                    },
                    modifier = Modifier.fillMaxHeight()
                )
            }
        }
    }
}

/**
 * Resetea el estado del pedido y regresa a la pantalla Start
 */
private fun cancelOrderAndNavigateToStart(
    viewModel: OrderViewModel, // ViewModel que mantiene el estado
    navController: NavHostController // Controlador de navegación
) {
    viewModel.resetOrder() // Limpia el pedido
    navController.popBackStack(CupcakeScreen.Start.name, inclusive = false) // Navega a Start
}

/**
 * Crea un intent para compartir los detalles del pedido
 */
private fun shareOrder(context: Context, subject: String, summary: String) {
    // Crea un Intent implícito ACTION_SEND con los detalles del pedido
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain" // Tipo de contenido
        putExtra(Intent.EXTRA_SUBJECT, subject) // Asunto del mensaje
        putExtra(Intent.EXTRA_TEXT, summary) // Texto del mensaje
    }
    // Lanza el intent usando chooser para que el usuario seleccione la app para compartir
    context.startActivity(
        Intent.createChooser(
            intent,
            context.getString(R.string.new_cupcake_order)
        )
    )
}
