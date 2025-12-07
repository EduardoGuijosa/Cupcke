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
package com.example.cupcake.ui
// Este archivo pertenece al paquete "ui" de la aplicación Cupcake

import androidx.compose.foundation.layout.Arrangement // Importa para organizar elementos en filas o columnas
import androidx.compose.foundation.layout.Column // Importa Column para apilar elementos verticalmente
import androidx.compose.foundation.layout.Row // Importa Row para organizar elementos horizontalmente
import androidx.compose.foundation.layout.fillMaxHeight // Permite a un elemento ocupar toda la altura disponible
import androidx.compose.foundation.layout.fillMaxWidth // Permite a un elemento ocupar todo el ancho disponible
import androidx.compose.foundation.layout.padding // Permite agregar espacios internos a los elementos
import androidx.compose.foundation.selection.selectable // Permite que un elemento sea seleccionable (ej. radio button)
import androidx.compose.material3.Button // Botón de Material3
import androidx.compose.material3.Divider // Línea divisoria
import androidx.compose.material3.OutlinedButton // Botón con borde
import androidx.compose.material3.RadioButton // Componente de botón de selección circular
import androidx.compose.material3.Text // Componente de texto
import androidx.compose.runtime.Composable // Marca una función como composable de Jetpack Compose
import androidx.compose.runtime.getValue // Para delegar la lectura de estado
import androidx.compose.runtime.mutableStateOf // Permite crear un estado mutable
import androidx.compose.runtime.saveable.rememberSaveable // Permite recordar el estado aunque la pantalla se recomponha
import androidx.compose.runtime.setValue // Para delegar la escritura de estado
import androidx.compose.ui.Alignment // Permite alinear elementos
import androidx.compose.ui.Modifier // Para modificar la apariencia o comportamiento de un elemento
import androidx.compose.ui.res.dimensionResource // Permite usar dimensiones definidas en XML
import androidx.compose.ui.res.stringResource // Permite usar strings definidos en XML
import androidx.compose.ui.tooling.preview.Preview // Permite previsualizar composables en Android Studio
import com.example.cupcake.R // Importa los recursos de la app
import com.example.cupcake.ui.components.FormattedPriceLabel // Importa un composable para mostrar precios
import com.example.cupcake.ui.theme.CupcakeTheme // Importa el tema de la app

/**
 * Composable que muestra la lista de elementos como opciones de [RadioButton],
 * [onSelectionChanged] lambda que notifica al composable padre cuando se selecciona un valor,
 * [onCancelButtonClicked] lambda que cancela la orden cuando el usuario hace clic en cancelar y
 * [onNextButtonClicked] lambda que dispara la navegación a la siguiente pantalla
 */
@Composable
fun SelectOptionScreen(
    subtotal: String, // Precio subtotal a mostrar
    options: List<String>, // Lista de opciones a mostrar como radio buttons
    onSelectionChanged: (String) -> Unit = {}, // Lambda que devuelve la opción seleccionada
    onCancelButtonClicked: () -> Unit = {}, // Lambda que se ejecuta al presionar "Cancelar"
    onNextButtonClicked: () -> Unit = {}, // Lambda que se ejecuta al presionar "Siguiente"
    modifier: Modifier = Modifier // Modifier para personalizar apariencia o layout
) {
    // Estado que guarda el valor seleccionado; se recuerda aunque la pantalla se recomponga
    var selectedValue by rememberSaveable { mutableStateOf("") }

    // Columna principal que contiene todo el contenido
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.SpaceBetween // Espacia elementos verticalmente al inicio y final
    ) {
        // Columna interna con padding
        Column(modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium))) {
            // Itera sobre cada opción y la dibuja como un RadioButton con texto
            options.forEach { item ->
                Row(
                    modifier = Modifier.selectable(
                        selected = selectedValue == item, // Marca la opción seleccionada
                        onClick = {
                            selectedValue = item // Actualiza el estado
                            onSelectionChanged(item) // Llama al lambda con el valor seleccionado
                        }
                    ),
                    verticalAlignment = Alignment.CenterVertically // Alinea radio button y texto verticalmente
                ) {
                    RadioButton(
                        selected = selectedValue == item, // Indica si está seleccionado
                        onClick = {
                            selectedValue = item // Actualiza el estado al hacer clic
                            onSelectionChanged(item) // Notifica al padre
                        }
                    )
                    Text(item) // Muestra el texto de la opción
                }
            }
            // Línea divisoria entre opciones y subtotal
            Divider(
                thickness = dimensionResource(R.dimen.thickness_divider),
                modifier = Modifier.padding(bottom = dimensionResource(R.dimen.padding_medium))
            )
            // Muestra el precio subtotal alineado al final
            FormattedPriceLabel(
                subtotal = subtotal,
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(
                        top = dimensionResource(R.dimen.padding_medium),
                        bottom = dimensionResource(R.dimen.padding_medium)
                    )
            )
        }

        // Fila para botones "Cancelar" y "Siguiente"
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_medium)),
            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_medium)), // Espacio entre botones
            verticalAlignment = Alignment.Bottom
        ) {
            // Botón con borde para cancelar
            OutlinedButton(
                modifier = Modifier.weight(1f), // Ocupa mitad del ancho disponible
                onClick = onCancelButtonClicked // Llama al lambda de cancelar
            ) {
                Text(stringResource(R.string.cancel)) // Texto "Cancelar"
            }

            // Botón principal para ir a la siguiente pantalla
            Button(
                modifier = Modifier.weight(1f),
                enabled = selectedValue.isNotEmpty(), // Solo habilitado si se seleccionó una opción
                onClick = onNextButtonClicked // Llama al lambda de siguiente
            ) {
                Text(stringResource(R.string.next)) // Texto "Siguiente"
            }
        }
    }
}

// Preview para visualizar el composable en Android Studio
@Preview
@Composable
fun SelectOptionPreview() {
    CupcakeTheme {
        SelectOptionScreen(
            subtotal = "299.99", // Precio de ejemplo
            options = listOf("Option 1", "Option 2", "Option 3", "Option 4"), // Opciones de ejemplo
            modifier = Modifier.fillMaxHeight() // Ocupa toda la altura
        )
    }
}
