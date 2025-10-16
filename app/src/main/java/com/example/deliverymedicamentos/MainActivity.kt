package com.example.deliverymedicamentos

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.appcompat.app.AppCompatActivity
import com.example.deliverymedicamentos.api.RetrofitClient
import com.example.deliverymedicamentos.model.Medicamento
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    // 1. Declaración de las Views (ya existente)
    private lateinit var btnScanBarcode: Button
    private lateinit var tvBarcodeResult: TextView
    private lateinit var tvMedicationDetails: TextView
    private lateinit var btnContinue: Button

    // 2. Definición del Launcher para el Escáner (Método Moderno)
    private val barcodeLauncher: ActivityResultLauncher<ScanOptions> =
        registerForActivityResult(ScanContract()) { result ->
            if (result.contents == null) {
                // El usuario canceló el escaneo
                Toast.makeText(this, "Escaneo Cancelado", Toast.LENGTH_SHORT).show()
            } else {
                // Escaneo exitoso: Iniciar la búsqueda con Retrofit
                val scannedCode = result.contents
                tvBarcodeResult.text = "Buscando medicamento con código: $scannedCode..."
                processBarcode(scannedCode)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 3. Inicialización de las Views (Binding - ya existente)
        btnScanBarcode = findViewById(R.id.btnScanBarcode)
        tvBarcodeResult = findViewById(R.id.tvBarcodeResult)
        tvMedicationDetails = findViewById(R.id.tvMedicationDetails)
        btnContinue = findViewById(R.id.btnContinue)

        // 4. Configuración de Listeners (ya existente)
        btnScanBarcode.setOnClickListener {
            startBarcodeScan()
        }

        btnContinue.setOnClickListener {
            // En el siguiente paso, esta acción nos llevará a la Activity de Pedido
            Toast.makeText(this, "Navegando a la gestión de pedidos...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun startBarcodeScan() {
        val options = ScanOptions()
        options.setPrompt("Escanea el código de barras del medicamento")
        options.setBeepEnabled(true)
        options.setOrientationLocked(true)
        barcodeLauncher.launch(options)
    }

    /**
     * Procesa el código de barras y realiza una llamada asíncrona a la API.
     * @param code El código de barras (String).
     */
    private fun processBarcode(code: String) {
        // Muestra un estado de carga o limpieza de resultados anteriores
        tvMedicationDetails.text = "Cargando detalles..."
        btnContinue.isEnabled = false // Deshabilitar hasta tener un resultado válido

        // 1. Obtener la llamada Retrofit: ¡NOMBRE DEL MÉTODO CORREGIDO!
        // Antes: getMedicamentoByBarcode(code)
        // Ahora: findByCodigoBarras(code)
        val call = RetrofitClient.apiService.findByCodigoBarras(code)

        // 2. Ejecutar la llamada de forma asíncrona
        call.enqueue(object : Callback<Medicamento> {

            // 3. Manejar la respuesta del servidor (código 200, 404, etc.)
            override fun onResponse(call: Call<Medicamento>, response: Response<Medicamento>) {
                tvBarcodeResult.text = "Código de Barras: $code" // Mostrar el código final

                if (response.isSuccessful) {
                    // Respuesta exitosa (código 2xx) y el cuerpo no es nulo
                    val medicamento = response.body()
                    if (medicamento != null) {
                        displayMedicationDetails(medicamento)
                        Toast.makeText(this@MainActivity, "¡Medicamento encontrado!", Toast.LENGTH_SHORT).show()
                        btnContinue.isEnabled = true // Habilitar si se encuentra
                    } else {
                        // Cuerpo nulo, posible 204 No Content
                        handleNotFound(code)
                    }
                } else {
                    // El servidor respondió, pero con un error (ej: 404 Not Found)
                    handleNotFound(code)
                    Log.e("API_ERROR", "Respuesta fallida: ${response.code()} - ${response.message()}")
                }
            }

            // 4. Manejar fallos de conexión (sin internet, servidor caído, BASE_URL incorrecta)
            override fun onFailure(call: Call<Medicamento>, t: Throwable) {
                // Error de red o conexión
                tvMedicationDetails.text = "ERROR DE CONEXIÓN:\nNo se pudo contactar al servidor. Verifique la conexión o la URL base (${RetrofitClient.BASE_URL})."
                Toast.makeText(this@MainActivity, "Error de conexión: ${t.message}", Toast.LENGTH_LONG).show()
                Log.e("API_FAILURE", "Fallo en la llamada a la API", t)
                btnContinue.isEnabled = false
            }
        })
    }

    /**
     * Muestra los detalles del medicamento en la UI.
     */
    private fun displayMedicationDetails(medicamento: Medicamento) {
        val details = "Nombre: ${medicamento.nombre}\n" +
                "Dosis: ${medicamento.dosis}\n" +
                "Presentación: ${medicamento.presentacion}\n" +
                "Precio: $${String.format("%.2f", medicamento.precio)}"
        tvMedicationDetails.text = details
    }

    /**
     * Maneja el escenario en que el medicamento no se encuentra.
     */
    private fun handleNotFound(code: String) {
        tvMedicationDetails.text = "Producto no encontrado.\nEl código $code no existe en la base de datos."
        btnContinue.isEnabled = true
        Toast.makeText(this@MainActivity, "Producto no encontrado.", Toast.LENGTH_LONG).show()
    }
}
