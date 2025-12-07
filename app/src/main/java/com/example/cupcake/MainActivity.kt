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
// Archivo principal de la app, que lanza la UI de Jetpack Compose

import android.os.Bundle // Para acceder al estado de la actividad
import androidx.activity.ComponentActivity // Clase base para actividades que usan Compose
import androidx.activity.compose.setContent // Para establecer el contenido de Compose
import androidx.activity.enableEdgeToEdge // Para habilitar diseño edge-to-edge
import com.example.cupcake.ui.theme.CupcakeTheme // Tema personalizado de la app

/**
 * MainActivity: actividad principal de la app Cupcake
 * Hereda de ComponentActivity que permite usar Jetpack Compose
 */
class MainActivity : ComponentActivity() {
    /**
     * onCreate: punto de entrada de la actividad
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        // Habilita el modo edge-to-edge, para que la UI se dibuje debajo de la barra de estado y navegación
        enableEdgeToEdge()

        // Llama al onCreate de la clase padre
        super.onCreate(savedInstanceState)

        // Establece el contenido de la actividad usando Compose
        setContent {
            // Aplica el tema de la app
            CupcakeTheme {
                // Llama al composable principal que contiene toda la app
                CupcakeApp()
            }
        }
    }
}

/*
NavController: Es responsable de navegar entre los destinos, es decir, las pantallas en tu app.
NavGraph: Realiza la asignación de los destinos componibles a los que se navegará.
NavHost: Es el elemento componible que funciona como contenedor para mostrar el destino actual del NavGraph.
 */
/*
Cómo agregar un NavHost a tu app
Un NavHost es un elemento componible que muestra otros destinos, según una ruta determinada.
Por ejemplo, si la ruta es Flavor, NavHost mostrará la pantalla para elegir el sabor de la magdalena.
Si la ruta es Summary, la app mostrará la pantalla de resumen.

Se destacan dos parámetros.

navController: Es una instancia de la clase NavHostController.
Puedes usar este objeto a fin de navegar entre pantallas, por ejemplo,
si llamas al método navigate() para navegar a otro destino.
Puedes obtener el NavHostController si llamas a rememberNavController() desde una función de componibilidad.
startDestination: Es una ruta de cadenas que define el destino que se muestra de forma predeterminada
cuando la app muestra el NavHost por primera vez.
En el caso de la app de Cupcake, esta debería ser la ruta Start.
 */