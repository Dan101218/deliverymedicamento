package com.example.deliverymedicamentos.api

import com.example.deliverymedicamentos.model.Medicamento
import retrofit2.Call
import retrofit2.http.*

/**
 * Interfaz de servicio que replica todos los endpoints del MedicamentoController
 * de la API de Spring Boot.
 */
interface MedicamentoApiService {

    // -----------------------------------------------------------------------
    // 1. GET (Consultas)
    // -----------------------------------------------------------------------

    /**
     * Corresponde a GET /api/v1/medicamentos
     * Obtiene una lista de todos los medicamentos.
     */
    @GET("medicamentos")
    fun findAll(): Call<List<Medicamento>>

    /**
     * Corresponde a GET /api/v1/medicamentos/{id}
     * Busca un medicamento por su ID.
     */
    @GET("medicamentos/{id}")
    fun findById(@Path("id") id: Long): Call<Medicamento>

    /**
     * Corresponde a GET /api/v1/medicamentos/barcode/{codigo}
     * Endpoint crucial para nuestra app de escaneo.
     */
    @GET("medicamentos/barcode/{codigo}")
    fun findByCodigoBarras(@Path("codigo") codigo: String): Call<Medicamento>

    // -----------------------------------------------------------------------
    // 2. POST (Creación)
    // -----------------------------------------------------------------------

    /**
     * Corresponde a POST /api/v1/medicamentos
     * Crea un nuevo medicamento.
     */
    @POST("medicamentos")
    fun create(@Body dto: Medicamento): Call<Medicamento>

    // -----------------------------------------------------------------------
    // 3. PUT (Actualización)
    // -----------------------------------------------------------------------

    /**
     * Corresponde a PUT /api/v1/medicamentos/{id}
     * Actualiza un medicamento existente.
     */
    @PUT("medicamentos/{id}")
    fun update(@Path("id") id: Long, @Body dto: Medicamento): Call<Medicamento>

    // -----------------------------------------------------------------------
    // 4. DELETE (Eliminación)
    // -----------------------------------------------------------------------

    /**
     * Corresponde a DELETE /api/v1/medicamentos/{id}
     * Elimina un medicamento por su ID.
     * Retorna Call<Void> ya que el backend devuelve ResponseEntity.noContent().build().
     */
    @DELETE("medicamentos/{id}")
    fun delete(@Path("id") id: Long): Call<Void>
}
