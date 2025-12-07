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

import androidx.lifecycle.ViewModel // Importa ViewModel para manejar datos de la UI y sobrevivir a cambios de configuración
import com.example.cupcake.data.OrderUiState // Importa la clase que representa el estado de la orden
import kotlinx.coroutines.flow.MutableStateFlow // Importa MutableStateFlow para manejar estados mutables y reactivos
import kotlinx.coroutines.flow.StateFlow // Importa StateFlow para exponer estados inmutables
import kotlinx.coroutines.flow.asStateFlow // Permite exponer MutableStateFlow como StateFlow
import kotlinx.coroutines.flow.update // Permite actualizar el estado de forma segura
import java.text.NumberFormat // Para formatear números como moneda
import java.text.SimpleDateFormat // Para formatear fechas en un patrón legible
import java.util.Calendar // Para manipular fechas y obtener la fecha actual
import java.util.Locale // Para manejar localización de fechas y moneda

/** Precio de un solo cupcake */
private const val PRICE_PER_CUPCAKE = 2.00

/** Costo adicional si la recogida es el mismo día */
private const val PRICE_FOR_SAME_DAY_PICKUP = 3.00

/**
 * [OrderViewModel] mantiene información sobre una orden de cupcake en términos de:
 * cantidad, sabor y fecha de recogida.
 * También sabe calcular el precio total basado en los detalles de la orden.
 */
class OrderViewModel : ViewModel() {

    /**
     * Estado de los cupcakes para esta orden
     */
    private val _uiState = MutableStateFlow(OrderUiState(pickupOptions = pickupOptions()))
    // _uiState: estado interno mutable
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()
    // uiState: estado expuesto como inmutable a la UI

    /**
     * Establece la cantidad [numberCupcakes] de cupcakes para esta orden y actualiza el precio
     */
    fun setQuantity(numberCupcakes: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                quantity = numberCupcakes, // Actualiza la cantidad
                price = calculatePrice(quantity = numberCupcakes) // Calcula el precio basado en la nueva cantidad
            )
        }
    }

    /**
     * Establece el [desiredFlavor] de los cupcakes para esta orden.
     * Solo se puede seleccionar un sabor para toda la orden.
     */
    fun setFlavor(desiredFlavor: String) {
        _uiState.update { currentState ->
            currentState.copy(flavor = desiredFlavor) // Actualiza el sabor
        }
    }

    /**
     * Establece la [pickupDate] para esta orden y actualiza el precio
     */
    fun setDate(pickupDate: String) {
        _uiState.update { currentState ->
            currentState.copy(
                date = pickupDate, // Actualiza la fecha de recogida
                price = calculatePrice(pickupDate = pickupDate) // Recalcula el precio según la fecha
            )
        }
    }

    /**
     * Reinicia el estado de la orden a los valores iniciales
     */
    fun resetOrder() {
        _uiState.value = OrderUiState(pickupOptions = pickupOptions())
        // Restablece la orden con las opciones de fecha predeterminadas
    }

    /**
     * Retorna el precio calculado basado en los detalles de la orden.
     */
    private fun calculatePrice(
        quantity: Int = _uiState.value.quantity, // Cantidad de cupcakes actual
        pickupDate: String = _uiState.value.date // Fecha de recogida actual
    ): String {
        var calculatedPrice = quantity * PRICE_PER_CUPCAKE // Precio base según cantidad

        // Si el usuario seleccionó la primera opción (hoy) para la recogida, agregar recargo
        if (pickupOptions()[0] == pickupDate) {
            calculatedPrice += PRICE_FOR_SAME_DAY_PICKUP
        }

        // Formatear el precio como moneda según la configuración local
        val formattedPrice = NumberFormat.getCurrencyInstance().format(calculatedPrice)
        return formattedPrice
    }

    /**
     * Retorna una lista de opciones de fecha comenzando con la fecha actual y los siguientes 3 días.
     */
    private fun pickupOptions(): List<String> {
        val dateOptions = mutableListOf<String>() // Lista mutable para guardar las fechas
        val formatter = SimpleDateFormat("E MMM d", Locale.getDefault()) // Formato de fecha abreviado (Ej: Lun Oct 27)
        val calendar = Calendar.getInstance() // Obtiene la fecha actual

        // Agregar la fecha actual y los siguientes 3 días
        repeat(4) {
            dateOptions.add(formatter.format(calendar.time)) // Formatear y agregar la fecha a la lista
            calendar.add(Calendar.DATE, 1) // Avanzar un día
        }
        return dateOptions
    }
}

