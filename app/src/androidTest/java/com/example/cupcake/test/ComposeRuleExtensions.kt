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
import androidx.annotation.StringRes
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.rules.ActivityScenarioRule

/**

 * 🔍 Encuentra un nodo semántico usando el ID de un recurso de tipo string.
 *
 * 📘 Explicación:
 * La función [onNodeWithText] del API de pruebas de Compose UI permite buscar
 * elementos de la interfaz que contienen cierto texto. Sin embargo, **no acepta
 * directamente IDs de recursos string** (por ejemplo, R.string.next).
 *
 * Esta función de extensión soluciona ese problema accediendo a la actividad actual
 * (a través de la propiedad `activity`) y obteniendo el texto real asociado al ID
 * del recurso. Luego pasa ese texto a [onNodeWithText] para realizar la búsqueda.
 *
 * Retorna un objeto [SemanticsNodeInteraction], que representa el nodo encontrado,
 * y sobre el cual se pueden realizar acciones o verificaciones (como hacer clic,
 * comprobar si está visible, etc.).
 */
fun <A : ComponentActivity> AndroidComposeTestRule<ActivityScenarioRule<A>, A>.onNodeWithStringId(
    @StringRes id: Int
): SemanticsNodeInteraction = onNodeWithText(activity.getString(id))

// -----------------------------------------------------------------------------
// 🧠 EXPLICACIÓN GENERAL:
// -----------------------------------------------------------------------------
// 📁 Archivo: onNodeWithStringId.kt
// 📍 Ubicación: carpeta "test" dentro del proyecto Cupcake.
//
// 🔧 Función principal:
// - Extiende las capacidades de prueba del framework "AndroidComposeTestRule".
// - Permite encontrar elementos de la interfaz Compose usando un recurso string
//   (por ejemplo: R.string.next_button) en lugar de escribir el texto manualmente.
//
// 🚀 Ejemplo de uso en una prueba Compose:
//     composeTestRule.onNodeWithStringId(R.string.next).performClick()
//
// 🧩 Relación con el resto de la app:
// - Se usa en los archivos de prueba instrumentada (por ejemplo CupcakeScreenTest.kt)
//   para automatizar interacciones con la UI.
// - Ayuda a mantener las pruebas actualizadas, incluso si cambian los textos en los recursos.
//   Así, si cambias el idioma o el texto mostrado, las pruebas seguirán funcionando.
//
// En resumen:
// 👉 Este archivo mejora la legibilidad y mantenimiento de las pruebas UI
//    al permitir usar IDs de recursos string directamente en los tests de Compose.

