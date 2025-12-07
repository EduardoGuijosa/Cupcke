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

import androidx.annotation.StringRes // Permite usar anotación @StringRes para recursos de texto
import androidx.compose.foundation.Image // Composable para mostrar imágenes
import androidx.compose.foundation.layout.Arrangement // Permite organizar elementos en filas o columnas
import androidx.compose.foundation.layout.Column // Columna para apilar elementos verticalmente
import androidx.compose.foundation.layout.Spacer // Composable para agregar espacio vacío
import androidx.compose.foundation.layout.fillMaxSize // Ocupa todo el espacio disponible
import androidx.compose.foundation.layout.fillMaxWidth // Ocupa todo el ancho disponible
import androidx.compose.foundation.layout.height // Define altura de un elemento
import androidx.compose.foundation.layout.padding // Agrega padding
import androidx.compose.foundation.layout.width // Define ancho de un elemento
import androidx.compose.foundation.layout.widthIn // Define ancho mínimo y máximo
import androidx.compose.material3.Button // Composable de botón Material3
import androidx.compose.material3.MaterialTheme // Permite usar tipografía y estilos del tema
import androidx.compose.material3.Text // Composable de texto
import androidx.compose.runtime.Composable // Marca función como composable
import androidx.compose.ui.Alignment // Permite alinear elementos
import androidx.compose.ui.Modifier // Para modificar apariencia o comportamiento
import androidx.compose.ui.res.dimensionResource // Permite usar dimensiones definidas en XML
import androidx.compose.ui.res.painterResource // Permite usar recursos de imagen
import androidx.compose.ui.res.stringResource // Permite usar recursos de string
import androidx.compose.ui.tooling.preview.Preview // Para previsualizar composables en Android Studio
import androidx.compose.ui.unit.dp // Para definir dimensiones en dp
import com.example.cupcake.R // Importa los recursos de la app
import com.example.cupcake.data.DataSource // Importa la fuente de datos
import com.example.cupcake.ui.theme.CupcakeTheme // Importa el tema de la app

/**
 * Composable que permite al usuario seleccionar la cantidad deseada de cupcakes y espera
 * una lambda [onNextButtonClicked] que recibe la cantidad seleccionada y dispara la navegación
 * a la siguiente pantalla
 */
// La primera pantalla presenta al usuario tres botones que corresponden a la cantidad de magdalenas que pedirá.
@Composable
fun StartOrderScreen(
    quantityOptions: List<Pair<Int, Int>>, // Lista de pares de recursos de texto y cantidad de cupcakes
    onNextButtonClicked: (Int) -> Unit, // Lambda que se dispara al hacer clic en un botón, recibe la cantidad
    modifier: Modifier = Modifier // Modifier para personalizar apariencia o layout
) {
    // Columna principal que organiza todos los elementos verticalmente
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.SpaceBetween // Espacia los elementos principales al inicio y final
    ) {
        // Primera columna: contiene imagen, título y espaciadores
        Column(
            modifier = Modifier.fillMaxWidth(), // Ocupa todo el ancho
            horizontalAlignment = Alignment.CenterHorizontally, // Centra horizontalmente
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)) // Espacio entre elementos
        ) {
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium))) // Espaciador superior
            Image(
                painter = painterResource(R.drawable.cupcake), // Imagen del cupcake
                contentDescription = null, // No descripción de accesibilidad
                modifier = Modifier.width(300.dp) // Ancho fijo de 300dp
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_medium))) // Espaciador entre imagen y texto
            Text(
                text = stringResource(R.string.order_cupcakes), // Texto de título "Ordena tus cupcakes"
                style = MaterialTheme.typography.headlineSmall // Usa tipografía del tema
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_small))) // Espaciador inferior
        }

        // Segunda columna: contiene los botones de cantidad
        Column(
            modifier = Modifier.fillMaxWidth(), // Ocupa todo el ancho
            horizontalAlignment = Alignment.CenterHorizontally, // Centrado horizontal
            verticalArrangement = Arrangement.spacedBy(
                dimensionResource(id = R.dimen.padding_medium) // Espacio entre botones
            )
        ) {
            // Itera sobre cada opción de cantidad y dibuja un botón personalizado
            quantityOptions.forEach { item ->
                SelectQuantityButton(
                    labelResourceId = item.first, // Recurso de texto para la etiqueta
                    onClick = { onNextButtonClicked(item.second) }, // Llama al lambda con la cantidad correspondiente
                    modifier = Modifier.fillMaxWidth(), // Botón ocupa todo el ancho
                )
            }
        }
    }
}

/**
 * Composable de botón personalizado que muestra [labelResourceId]
 * y dispara la lambda [onClick] cuando se presiona
 */
/*
La pantalla consta de una sola columna, con una imagen y texto, junto con tres botones personalizados
para pedir diferentes cantidades de magdalenas.
Los botones personalizados se implementan a través del elemento composable SelectQuantityButton,
que también está en StartOrderScreen.kt.
 */
@Composable
fun SelectQuantityButton(
    @StringRes labelResourceId: Int, // Recurso de string para el texto del botón
    onClick: () -> Unit, // Lambda que se ejecuta al presionar el botón
    modifier: Modifier = Modifier // Modifier para personalización
) {
    Button(
        onClick = onClick, // Ejecuta la lambda
        modifier = modifier.widthIn(min = 250.dp) // Ancho mínimo de 250dp
    ) {
        Text(stringResource(labelResourceId)) // Texto del botón
    }
}

// Preview para Android Studio
@Preview
@Composable
fun StartOrderPreview() {
    CupcakeTheme {
        StartOrderScreen(
            quantityOptions = DataSource.quantityOptions, // Datos de ejemplo
            onNextButtonClicked = {}, // Lambda vacía para preview
            modifier = Modifier
                .fillMaxSize() // Ocupa todo el tamaño
                .padding(dimensionResource(R.dimen.padding_medium)) // Padding general
        )
    }
}

