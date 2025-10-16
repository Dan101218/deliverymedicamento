package com.example.deliverymedicamentos.model

import com.google.gson.annotations.SerializedName

/**
 * Data Class que representa la estructura de un Medicamento tal como lo devuelve la API de Spring Boot.
 *
 * @property id ID único del medicamento.
 * @property nombre Nombre comercial o genérico del medicamento.
 * @property dosis Fuerza o concentración (ej: "500mg").
 * @property presentacion Tipo de envase o formato (ej: "Comprimidos x 20").
 * @property codigoBarras El código EAN-13 o UPC asociado al producto.
 * @property precio Precio unitario o de venta (usando Double para valores decimales).
 */
data class Medicamento(
    val id: Long,
    val nombre: String,
    val dosis: String,
    val presentacion: String,

    // Utilizamos @SerializedName si el nombre en JSON de la API difiere del nombre en Kotlin
    @SerializedName("codigo_barras")
    val codigoBarras: String,

    val precio: Double
)
