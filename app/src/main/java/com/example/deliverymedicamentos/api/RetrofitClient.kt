package com.example.deliverymedicamentos.api

import com.example.deliverymedicamentos.model.Medicamento
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Singleton para configurar y proveer la instancia de Retrofit.
 *
 * NOTA: La variable BASE_URL se hizo pública para que MainActivity
 * pueda mostrarla en el mensaje de error si hay un fallo de conexión.
 */
object RetrofitClient {

    // URL base de tu API de Spring Boot.
    // ¡Actualiza esta URL a la IP de tu red local si estás usando un emulador o dispositivo real!
    // Por ejemplo: "http://192.168.1.10:8080/api/v1/"
    // Usamos 10.0.2.2 para el emulador (que se mapea a localhost de la máquina host)
    const val BASE_URL = "http://10.40.55.191:9091/api/v1/medicamentos/"

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val apiService: MedicamentoApiService by lazy {
        retrofit.create(MedicamentoApiService::class.java)
    }
}
