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
package com.example.cupcake.test

import android.icu.util.Calendar
import androidx.activity.ComponentActivity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import com.example.cupcake.CupcakeApp
import com.example.cupcake.CupcakeScreen
import com.example.cupcake.R
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import java.text.SimpleDateFormat
import java.util.Locale

// 🧭 Clase que contiene pruebas automatizadas para verificar la navegación
// entre las diferentes pantallas de la aplicación Cupcake.
class CupcakeScreenNavigationTest {


    /**
     * 📘 Nota:
     * Se usa `ComponentActivity` en lugar de `MainActivity` porque las pruebas requieren
     * una actividad vacía donde se pueda cargar el contenido que se quiere probar.
     */
    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    // Controlador de navegación de prueba que simula el comportamiento del NavHostController real
    private lateinit var navController: TestNavHostController

    // 🔧 Antes de cada prueba, se configura el controlador de navegación
    @Before
    fun setupCupcakeNavHost() {
        composeTestRule.setContent {
            // Se crea el controlador de navegación y se agrega un "navigator" de tipo Compose
            navController = TestNavHostController(LocalContext.current).apply {
                navigatorProvider.addNavigator(ComposeNavigator())
            }
            // Se carga la app Cupcake con el controlador de navegación configurado
            CupcakeApp(navController = navController)
        }
    }

    // ✅ Prueba 1: Verifica que la primera pantalla al iniciar sea la pantalla de inicio (Start)
    @Test
    fun cupcakeNavHost_verifyStartDestination() {
        navController.assertCurrentRouteName(CupcakeScreen.Start.name)
    }

    // ✅ Prueba 2: Verifica que el botón "Back" no se muestre en la pantalla inicial
    @Test
    fun cupcakeNavHost_verifyBackNavigationNotShownOnStartOrderScreen() {
        val backText = composeTestRule.activity.getString(R.string.back_button)
        composeTestRule.onNodeWithContentDescription(backText).assertDoesNotExist()
    }

    // ✅ Prueba 3: Verifica que al hacer clic en "One Cupcake" se navegue a la pantalla de selección de sabor
    @Test
    fun cupcakeNavHost_clickOneCupcake_navigatesToSelectFlavorScreen() {
        composeTestRule.onNodeWithStringId(R.string.one_cupcake)
            .performClick()
        navController.assertCurrentRouteName(CupcakeScreen.Flavor.name)
    }

    // ✅ Prueba 4: Verifica que al presionar "Next" en la pantalla de sabor, se navegue a la de fecha de recogida
    @Test
    fun cupcakeNavHost_clickNextOnFlavorScreen_navigatesToPickupScreen() {
        navigateToFlavorScreen()
        composeTestRule.onNodeWithStringId(R.string.next)
            .performClick()
        navController.assertCurrentRouteName(CupcakeScreen.Pickup.name)
    }

    // ✅ Prueba 5: Verifica que al presionar "Atrás" desde la pantalla de sabor se regrese al inicio
    @Test
    fun cupcakeNavHost_clickBackOnFlavorScreen_navigatesToStartOrderScreen() {
        navigateToFlavorScreen()
        performNavigateUp()
        navController.assertCurrentRouteName(CupcakeScreen.Start.name)
    }

    // ✅ Prueba 6: Verifica que al presionar "Cancel" en la pantalla de sabor se regrese al inicio
    @Test
    fun cupcakeNavHost_clickCancelOnFlavorScreen_navigatesToStartOrderScreen() {
        navigateToFlavorScreen()
        composeTestRule.onNodeWithStringId(R.string.cancel)
            .performClick()
        navController.assertCurrentRouteName(CupcakeScreen.Start.name)
    }

    // ✅ Prueba 7: Verifica que al seleccionar fecha y presionar "Next" se navegue al resumen
    @Test
    fun cupcakeNavHost_clickNextOnPickupScreen_navigatesToSummaryScreen() {
        navigateToPickupScreen()
        composeTestRule.onNodeWithText(getFormattedDate())
            .performClick()
        composeTestRule.onNodeWithStringId(R.string.next)
            .performClick()
        navController.assertCurrentRouteName(CupcakeScreen.Summary.name)
    }

    // ✅ Prueba 8: Verifica que al presionar "Atrás" desde la pantalla de fecha se regrese a la de sabor
    @Test
    fun cupcakeNavHost_clickBackOnPickupScreen_navigatesToFlavorScreen() {
        navigateToPickupScreen()
        performNavigateUp()
        navController.assertCurrentRouteName(CupcakeScreen.Flavor.name)
    }

    // ✅ Prueba 9: Verifica que al presionar "Cancel" desde la pantalla de fecha se regrese al inicio
    @Test
    fun cupcakeNavHost_clickCancelOnPickupScreen_navigatesToStartOrderScreen() {
        navigateToPickupScreen()
        composeTestRule.onNodeWithStringId(R.string.cancel)
            .performClick()
        navController.assertCurrentRouteName(CupcakeScreen.Start.name)
    }

    // ✅ Prueba 10: Verifica que al cancelar desde la pantalla de resumen se regrese al inicio
    @Test
    fun cupcakeNavHost_clickCancelOnSummaryScreen_navigatesToStartOrderScreen() {
        navigateToSummaryScreen()
        composeTestRule.onNodeWithStringId(R.string.cancel)
            .performClick()
        navController.assertCurrentRouteName(CupcakeScreen.Start.name)
    }

    // 🔹 Función auxiliar que simula navegar hasta la pantalla de sabor
    private fun navigateToFlavorScreen() {
        composeTestRule.onNodeWithStringId(R.string.one_cupcake)
            .performClick()
        composeTestRule.onNodeWithStringId(R.string.chocolate)
            .performClick()
    }

    // 🔹 Función auxiliar que simula navegar hasta la pantalla de fecha
    private fun navigateToPickupScreen() {
        navigateToFlavorScreen()
        composeTestRule.onNodeWithStringId(R.string.next)
            .performClick()
    }

    // 🔹 Función auxiliar que simula navegar hasta la pantalla de resumen
    private fun navigateToSummaryScreen() {
        navigateToPickupScreen()
        composeTestRule.onNodeWithText(getFormattedDate())
            .performClick()
        composeTestRule.onNodeWithStringId(R.string.next)
            .performClick()
    }

    // 🔹 Función auxiliar para simular el clic en el botón de retroceso
    private fun performNavigateUp() {
        val backText = composeTestRule.activity.getString(R.string.back_button)
        composeTestRule.onNodeWithContentDescription(backText).performClick()
    }

    // 🔹 Función auxiliar que obtiene la fecha formateada (por ejemplo, "Wed Jul 21")
    private fun getFormattedDate(): String {
        val calendar = Calendar.getInstance()
        calendar.add(java.util.Calendar.DATE, 1)
        val formatter = SimpleDateFormat("E MMM d", Locale.getDefault())
        return formatter.format(calendar.time)
    }


}

// -----------------------------------------------------------------------------
// 🧠 EXPLICACIÓN GENERAL DEL ARCHIVO
// -----------------------------------------------------------------------------
// 📁 Archivo: CupcakeScreenNavigationTest.kt
// 📍 Ubicación: carpeta "androidTest" → "com.example.cupcake.test"
//
// 🔧 Propósito:
// Este archivo contiene **pruebas de navegación (Navigation Tests)** que verifican
// si las transiciones entre pantallas dentro de la app Cupcake funcionan correctamente.
//
// 🧩 Cómo funciona:
// - Usa `TestNavHostController` para simular el comportamiento del sistema de navegación
//   de Jetpack Compose (NavHost).
// - Carga la app `CupcakeApp()` con un controlador de navegación falso.
// - Simula clics en botones como “Next”, “Cancel”, “Back”, y verifica que la app
//   cambie de pantalla según lo esperado.
//
// 🔗 Relación con otros archivos:
// - Se relaciona con `CupcakeApp` (archivo principal que define la navegación).
// - Usa los valores de `CupcakeScreen` (enum con los nombres de las pantallas).
// - Usa recursos de texto de `res/values/strings.xml`.
// - Usa funciones auxiliares (`onNodeWithStringId`) para encontrar textos por ID.
//
// 🧁 En resumen:
// Este archivo prueba toda la **lógica de navegación** de la app Cupcake.
// Garantiza que al presionar botones de “Next”, “Cancel” o “Back”, la aplicación
// se comporte de manera correcta, navegando entre las pantallas:
// Start → Flavor → Pickup → Summary.

