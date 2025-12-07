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
// -------------------------
// Definición del paquete
// -------------------------
package com.example.cupcake.ui.components
// Indica que este archivo pertenece al paquete "ui.components" de la app Cupcake

// -------------------------
// Importaciones necesarias
// -------------------------
import androidx.compose.material3.MaterialTheme // Importa MaterialTheme para estilos de UI
import androidx.compose.material3.Text // Importa el componente Text de Compose para mostrar texto
import androidx.compose.runtime.Composable // Importa @Composable, que permite definir funciones de UI
import androidx.compose.ui.Modifier // Importa Modifier, para modificar layouts y estilos
import androidx.compose.ui.res.stringResource // Permite obtener strings de los recursos (strings.xml)
import com.example.cupcake.R // Importa los recursos de la app, como strings o imágenes

// -------------------------
// Comentario de documentación (KDoc)
/**
 * Composable que muestra un [subtotal] formateado como precio en pantalla.
 *
 * @param subtotal Texto con el valor del subtotal (por ejemplo: "$5.99").
 * @param modifier Modificador opcional para ajustar el layout del componente.
 */
@Composable // Indica que esta función es un Composable, es decir, un bloque de UI que puede ser llamado en la interfaz
fun FormattedPriceLabel(
    subtotal: String, // Parámetro obligatorio: el subtotal que se va a mostrar
    modifier: Modifier = Modifier // Parámetro opcional: permite modificar la apariencia o layout, por defecto sin cambios
) {
    // Componente de texto que mostrará el subtotal formateado
    Text(
        // Toma la cadena de recursos "subtotal_price" y reemplaza el placeholder con el subtotal
        text = stringResource(R.string.subtotal_price, subtotal),

        // Aplica cualquier modificación pasada desde el parámetro 'modifier'
        modifier = modifier,

        // Define el estilo de texto usando el tema Material, en este caso headlineSmall
        style = MaterialTheme.typography.headlineSmall
    )
}
