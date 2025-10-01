package com.example.formulariop3

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val PREFS_NAME = "mis_preferencias" //aqui se guardan los datos
    private val KEY_NOMBRE = "nombre"
    private val KEY_APELLIDO = "apellido"
    private val KEY_EDAD = "edad"
    private val KEY_VIVO = "vivo"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtApellido = findViewById<EditText>(R.id.edtApellido)
        val edtEdad = findViewById<EditText>(R.id.edtEdad)
        val edtVivo = findViewById<EditText>(R.id.edtVivo)
        val txtContenido = findViewById<TextView>(R.id.txtContenido)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnLimpiar = findViewById<Button>(R.id.btnLimpiar)

        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)


        mostrarContenido(txtContenido, prefs)// Mostrar datos guardados al abrir la app

        btnGuardar.setOnClickListener {
            val nombre = edtNombre.text.toString()
            val apellido = edtApellido.text.toString()
            val edadTexto = edtEdad.text.toString()
            val vivoTexto = edtVivo.text.toString().lowercase()

            if (nombre.isEmpty() || apellido.isEmpty() || edadTexto.isEmpty() || vivoTexto.isEmpty()) { //validar si un campo esta vacio
                Toast.makeText(this, "Por favor completa todos los campos mendiga", Toast.LENGTH_SHORT).show()
            } else {
                val edad = edadTexto.toIntOrNull()
                if (edad == null || edad >= 100 || edad <= 0) {//validar si la edad es menor a 0 y que no es pase de 100
                    Toast.makeText(this, "Edad inválida, qpdo papi eres chavelo o q", Toast.LENGTH_SHORT).show()
                } else {
                    val vivo = when (vivoTexto) {
                        "vivo" -> true
                        "muerto" -> false
                        else -> null
                    }

                    if (vivo == null) {
                        Toast.makeText(this, "Escribele si estas 'vivo' o 'muerto' mi rey ", Toast.LENGTH_SHORT).show()
                    } else {
                        prefs.edit()
                            .putString(KEY_NOMBRE, nombre)//se guarda el nombre
                            .putString(KEY_APELLIDO, apellido)// se guarda el apeido y asi con todo lo demas
                            .putInt(KEY_EDAD, edad)
                            .putBoolean(KEY_VIVO, vivo)
                            .apply()

                        edtNombre.text.clear()//ya ps se limpian los campos
                        edtApellido.text.clear()
                        edtEdad.text.clear()
                        edtVivo.text.clear()

                        mostrarContenido(txtContenido, prefs)
                        Toast.makeText(this, "Información guardada", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        btnLimpiar.setOnClickListener {
            prefs.edit().clear().apply()
            mostrarContenido(txtContenido, prefs)
            Toast.makeText(this, "Información borrada", Toast.LENGTH_SHORT).show()
        }
    }

    private fun mostrarContenido(txtContenido: TextView, prefs: android.content.SharedPreferences) {
        val nombre = prefs.getString(KEY_NOMBRE, null)//recupera los valores de estas chingaderas que se guardaron
        val apellido = prefs.getString(KEY_APELLIDO, null)
        val edad = prefs.getInt(KEY_EDAD, -1)
        val vivo = if (prefs.contains(KEY_VIVO)) prefs.getBoolean(KEY_VIVO, false) else null

        if (nombre == null || apellido == null || edad == -1 || vivo == null) {
            txtContenido.text = "No hay información guardada"
            txtContenido.setTextColor(Color.RED)
        } else {//muestra los datos si existen ahi abajito si los ves o estas cegaton?
            val estado = if (vivo) "Vivo" else "Muerto"
            txtContenido.text = "Nombre: $nombre\nApellido: $apellido\nEdad: $edad\nEstado: $estado"
            txtContenido.setTextColor(Color.BLACK)
        }
    }
}
