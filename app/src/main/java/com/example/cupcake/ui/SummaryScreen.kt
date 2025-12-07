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
// Archivo pertenece al paquete ui de la app Cupcake

import androidx.compose.foundation.layout.Arrangement // Permite organizar elementos vertical u horizontalmente
import androidx.compose.foundation.layout.Column // Composable para organizar elementos verticalmente
import androidx.compose.foundation.layout.Row // Composable para organizar elementos horizontalmente
import androidx.compose.foundation.layout.Spacer // Composable que agrega espacio vacío
import androidx.compose.foundation.layout.fillMaxHeight // Ocupa toda la altura disponible
import androidx.compose.foundation.layout.fillMaxWidth // Ocupa todo el ancho disponible
import androidx.compose.foundation.layout.height // Define la altura de un elemento
import androidx.compose.foundation.layout.padding // Permite agregar padding
import androidx.compose.material3.Button // Botón Material3
import androidx.compose.material3.Divider // Línea divisoria
import androidx.compose.material3.OutlinedButton // Botón con borde
import androidx.compose.material3.Text // Composable de texto
import androidx.compose.runtime.Composable // Marca función como composable
import androidx.compose.ui.Alignment // Permite alinear elementos
import androidx.compose.ui.Modifier // Modificador de apariencia o comportamiento
import androidx.compose.ui.platform.LocalContext // Permite acceder al contexto de Android
import androidx.compose.ui.res.dimensionResource // Permite usar dimensiones definidas en XML
import androidx.compose.ui.res.stringResource // Permite usar recursos de string
import androidx.compose.ui.text.font.FontWeight // Permite establecer grosor de fuente
import androidx.compose.ui.tooling.preview.Preview // Para previsualizar composables
import com.example.cupcake.R // Recursos de la app
import com.example.cupcake.data.OrderUiState // Clase que representa el estado del pedido
import com.example.cupcake.ui.components.FormattedPriceLabel // Composable para mostrar precio formateado
import com.example.cupcake.ui.theme.CupcakeTheme // Tema de la app

/**
 * Este composable espera [orderUiState] que representa el estado del pedido, [onCancelButtonClicked]
 * lambda que cancela el pedido y pasa el pedido final a [onSendButtonClicked]
 * lambda
 */
@Composable
fun OrderSummaryScreen(
    orderUiState: OrderUiState, // Estado del pedido con cantidad, sabor, fecha y precio
    onCancelButtonClicked: () -> Unit, // Lambda que se ejecuta al presionar cancelar
    onSendButtonClicked: (String, String) -> Unit, // Lambda que se ejecuta al enviar el pedido
    modifier: Modifier = Modifier // Modificador para personalizar apariencia o layout
) {
    val resources = LocalContext.current.resources
    // Accede a los recursos del contexto actual de Android

    val numberOfCupcakes = resources.getQuantityString(
        R.plurals.cupcakes, // Recurso plural definido en XML
        orderUiState.quantity, // Cantidad de cupcakes seleccionada
        orderUiState.quantity // Valor que se reemplaza en el string plural
    )
    // Carga y formatea un recurso de string con los parámetros (cantidad pluralizada)

    val orderSummary = stringResource(
        R.string.order_details, // Recurso de string que contiene plantilla de resumen
        numberOfCupcakes, // Reemplaza {0} con la cantidad pluralizada
        orderUiState.flavor, // Reemplaza {1} con el sabor seleccionado
        orderUiState.date, // Reemplaza {2} con la fecha de recogida
        orderUiState.quantity // Reemplaza {3} con la cantidad (por si se usa)
    )
    val newOrder = stringResource(R.string.new_cupcake_order)
    // Texto para el asunto del correo o mensaje

    // Crear lista de líneas de resumen del pedido para mostrar en pantalla
    val items = listOf(
        // Línea 1: cantidad seleccionada
        Pair(stringResource(R.string.quantity), numberOfCupcakes),
        // Línea 2: sabor seleccionado
        Pair(stringResource(R.string.flavor), orderUiState.flavor),
        // Línea 3: fecha de recogida seleccionada
        Pair(stringResource(R.string.pickup_date), orderUiState.date)
    )

    // Columna principal que organiza todo verticalmente
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.SpaceBetween // Espacio entre la parte superior e inferior
    ) {
        // Columna que contiene resumen de pedido y precio
        Column(
            modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium)), // Padding general
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)) // Espacio entre elementos
        ) {
            // Itera sobre cada línea del resumen
            items.forEach { item ->
                Text(item.first.uppercase()) // Título de la línea en mayúsculas (ej. "CANTIDAD")
                Text(text = item.second, fontWeight = FontWeight.Bold) // Valor en negrita
                Divider(thickness = dimensionResource(R.dimen.thickness_divider)) // Línea divisoria
            }
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_small))) // Espacio después del resumen
            FormattedPriceLabel(
                subtotal = orderUiState.price, // Muestra el precio total
                modifier = Modifier.align(Alignment.End) // Alineado a la derecha
            )
        }

        // Fila inferior con botones Enviar y Cancelar
        Row(
            modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium)) // Padding alrededor
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)) // Espacio entre botones
            ) {
                Button(
                    modifier = Modifier.fillMaxWidth(), // Botón ocupa todo el ancho
                    onClick = { onSendButtonClicked(newOrder, orderSummary) } // Ejecuta lambda de enviar
                ) {
                    Text(stringResource(R.string.send)) // Texto del botón "Enviar"
                }
                OutlinedButton(
                    modifier = Modifier.fillMaxWidth(), // Botón ocupa todo el ancho
                    onClick = onCancelButtonClicked // Ejecuta lambda de cancelar
                ) {
                    Text(stringResource(R.string.cancel)) // Texto del botón "Cancelar"
                }
            }
        }
    }
}

// Preview para Android Studio
@Preview
@Composable
fun OrderSummaryPreview() {
    CupcakeTheme {
        OrderSummaryScreen(
            orderUiState = OrderUiState(0, "Test", "Test", "$300.00"), // Estado de prueba
            onSendButtonClicked = { subject: String, summary: String -> }, // Lambda vacía para preview
            onCancelButtonClicked = {}, // Lambda vacía
            modifier = Modifier.fillMaxHeight() // Ocupa toda la altura
        )
    }
}
