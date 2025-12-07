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

import androidx.navigation.NavController
import org.junit.Assert

/**

 * 🧭 Extensión personalizada para la clase [NavController] usada en pruebas.
 *
 * Esta función verifica que la ruta actual del controlador de navegación (NavController)
 * coincida con la ruta esperada pasada como parámetro.
 *
 * Es especialmente útil en pruebas instrumentadas o de integración,
 * cuando se desea comprobar si la navegación entre pantallas se realizó correctamente.
 *
 * @param expectedRouteName Nombre de la ruta esperada a la que se debe haber navegado.
 */
fun NavController.assertCurrentRouteName(expectedRouteName: String) {
    // ✅ Compara la ruta actual (route) del destino en el BackStack con la esperada.
    Assert.assertEquals(expectedRouteName, currentBackStackEntry?.destination?.route)
}

// -----------------------------------------------------------------------------
// 🧠 EXPLICACIÓN GENERAL DEL ARCHIVO
// -----------------------------------------------------------------------------
// 📁 Archivo: assertCurrentRouteName.kt
// 📍 Ubicación: carpeta "androidTest" o "test"
//
// 🔧 Propósito:
// Define una función de extensión para `NavController` que permite verificar,
// durante las pruebas, si la aplicación está mostrando la pantalla correcta.
//
// ⚙️ Cómo funciona:
// - Obtiene la entrada actual del BackStack (`currentBackStackEntry`).
// - Accede a la propiedad `destination.route`, que indica el nombre de la ruta actual.
// - Usa `Assert.assertEquals()` para comparar la ruta actual con la esperada.
//
// 🔗 Relación con otros archivos:
// - Se usa dentro de las pruebas del proyecto (por ejemplo en `CupcakeOrderScreenTest.kt`)
//   para validar la navegación entre pantallas en la app Cupcake.
// - Complementa el sistema de navegación configurado en el archivo de rutas (NavGraph).
//
// 🧁 En resumen:
// Esta función sirve como una herramienta de verificación en pruebas,
// asegurando que la app navegue correctamente entre pantallas según la lógica del flujo.

