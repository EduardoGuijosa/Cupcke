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

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.cupcake.R
import com.example.cupcake.data.DataSource
import com.example.cupcake.data.OrderUiState
import com.example.cupcake.ui.OrderSummaryScreen
import com.example.cupcake.ui.SelectOptionScreen
import com.example.cupcake.ui.StartOrderScreen
import org.junit.Rule
import org.junit.Test

/**

 * 🧪 Clase de pruebas para verificar el comportamiento de las pantallas
 * de la aplicación Cupcake.
 *
 * Contiene varios métodos de prueba que comprueban si los textos, botones
 * y elementos de la interfaz se muestran y funcionan correctamente en
 * las pantallas principales: inicio, selección y resumen del pedido.
 */
class CupcakeOrderScreenTest {

    /**

     * 📘 Nota:
     * Se usa `ComponentActivity` en lugar de `MainActivity` porque en las pruebas
     * se necesita una actividad vacía para cargar solo la interfaz que se va a probar.
     */
    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    // 🧁 Se crea un estado falso (fake) del pedido para usarlo en las pruebas del resumen.
    private val fakeOrderUiState = OrderUiState(
        quantity = 6,
        flavor = "Vanilla",
        date = "Wed Jul 21",
        price = "$100",
        pickupOptions = listOf()
    )

    /**

     * ✅ Prueba 1:
     * Verifica que cuando se carga la pantalla StartOrderScreen, todas las opciones
     * de cantidad de cupcakes se muestren correctamente.
     */
    @Test
    fun startOrderScreen_verifyContent() {

        // Cuando se carga la pantalla StartOrderScreen
        composeTestRule.setContent {
            StartOrderScreen(
                quantityOptions = DataSource.quantityOptions,
                onNextButtonClicked = {}
            )
        }

        // Entonces, todas las opciones se deben mostrar en la pantalla.
        DataSource.quantityOptions.forEach {
            composeTestRule.onNodeWithStringId(it.first).assertIsDisplayed()
        }
    }

    /**

     * ✅ Prueba 2:
     * Verifica que al cargar la pantalla SelectOptionScreen, se muestren todas las
     * opciones de sabor, el subtotal y que el botón "Next" esté deshabilitado al inicio.
     */
    @Test
    fun selectOptionScreen_verifyContent() {
        // Dadas las opciones de sabor
        val flavors = listOf("Vanilla", "Chocolate", "Hazelnut", "Cookie", "Mango")
        // Y un subtotal
        val subtotal = "$100"

        // Cuando se carga la pantalla SelectOptionScreen
        composeTestRule.setContent {
            SelectOptionScreen(subtotal = subtotal, options = flavors)
        }

        // Entonces, todas las opciones se deben mostrar
        flavors.forEach { flavor ->
            composeTestRule.onNodeWithText(flavor).assertIsDisplayed()
        }

        // Y el subtotal se muestra correctamente con el formato del string resource
        composeTestRule.onNodeWithText(
            composeTestRule.activity.getString(
                R.string.subtotal_price,
                subtotal
            )
        ).assertIsDisplayed()

        // Finalmente, el botón "Next" debe estar deshabilitado
        composeTestRule.onNodeWithStringId(R.string.next).assertIsNotEnabled()
    }

    /**

     * ✅ Prueba 3:
     * Verifica que cuando el usuario selecciona una opción de sabor,
     * el botón "Next" se habilite.
     */
    @Test
    fun selectOptionScreen_optionSelected_NextButtonEnabled() {
        // Dadas las opciones de sabor
        val flavours = listOf("Vanilla", "Chocolate", "Hazelnut", "Cookie", "Mango")
        // Y un subtotal
        val subTotal = "$100"

        // Cuando se carga la pantalla SelectOptionScreen
        composeTestRule.setContent {
            SelectOptionScreen(subtotal = subTotal, options = flavours)
        }

        // Y el usuario selecciona "Vanilla"
        composeTestRule.onNodeWithText("Vanilla").performClick()

        // Entonces el botón "Next" debe estar habilitado
        composeTestRule.onNodeWithStringId(R.string.next).assertIsEnabled()
    }

    /**

     * ✅ Prueba 4:
     * Verifica que al mostrar la pantalla OrderSummaryScreen, los datos del pedido
     * (sabor, fecha y precio) se muestren correctamente.
     */
    @Test
    fun summaryScreen_verifyContentDisplay() {
        // Cuando se carga la pantalla de resumen de pedido
        composeTestRule.setContent {
            OrderSummaryScreen(
                orderUiState = fakeOrderUiState,
                onCancelButtonClicked = {},
                onSendButtonClicked = { _, _ -> },
            )
        }

        // Entonces se deben mostrar los datos del pedido
        composeTestRule.onNodeWithText(fakeOrderUiState.flavor).assertIsDisplayed()
        composeTestRule.onNodeWithText(fakeOrderUiState.date).assertIsDisplayed()
        composeTestRule.onNodeWithText(
            composeTestRule.activity.getString(
                R.string.subtotal_price,
                fakeOrderUiState.price
            )
        ).assertIsDisplayed()
    }
}

// -----------------------------------------------------------------------------
// 🧠 EXPLICACIÓN GENERAL DEL ARCHIVO
// -----------------------------------------------------------------------------
// 📁 Archivo: CupcakeOrderScreenTest.kt
// 📍 Ubicación: carpeta "androidTest" → "com.example.cupcake.test"
//
// 🔧 Propósito:
// Contiene **pruebas automáticas de interfaz (UI Tests)** que validan que las
// pantallas principales de la app Cupcake funcionen correctamente.
// Estas pruebas usan el framework **Jetpack Compose Testing**.
//
// 🧩 Cómo funciona:
// - Crea una "regla de prueba" (composeTestRule) para ejecutar pantallas Compose.
// - Carga manualmente las pantallas StartOrderScreen, SelectOptionScreen y
//   OrderSummaryScreen con datos simulados.
// - Verifica que los textos, botones y estados (habilitado/deshabilitado)
//   sean los esperados.
//
// 🔗 Relación con otros archivos:
// - Usa los recursos del paquete `data` (OrderUiState, DataSource).
// - Usa los componentes UI del paquete `ui` (las pantallas principales).
// - Usa los recursos de texto definidos en `res/values/strings.xml`.
// - Usa la función `onNodeWithStringId()` del archivo `onNodeWithStringId.kt`
//   para buscar elementos usando IDs de texto.
//
// 🧁 En resumen:
// Este archivo garantiza que la experiencia del usuario sea correcta,
// comprobando que las pantallas muestran la información esperada
// y que los botones reaccionan de forma adecuada.
