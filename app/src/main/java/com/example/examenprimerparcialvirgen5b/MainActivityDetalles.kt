package com.example.examenprimerparcialvirgen5b

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.examenprimerparcialvirgen5b.databinding.ActivityMainDetallesBinding

class MainActivityDetalles : AppCompatActivity() {

    // View Binding
    private lateinit var binding: ActivityMainDetallesBinding

    // Lista de contactos y posición actual
    private lateinit var listaContactos: ArrayList<Agenda>
    private var indiceActual = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configurar View Binding
        binding = ActivityMainDetallesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recibir los datos del Intent
        recibirDatos()

        // Configurar navegación
        configurarNavegacion()

        // Configurar botón Salir
        configurarBotonSalir()

        // Mostrar el contacto actual
        mostrarContactoActual()
    }

    private fun recibirDatos() {
        // Usando getSerializableExtra con casting seguro
        @Suppress("DEPRECATION")
        listaContactos = intent.getSerializableExtra("contactos") as? ArrayList<Agenda> ?: ArrayList()
        indiceActual = intent.getIntExtra("indice_actual", 0)

        // Validar que el índice esté dentro del rango
        if (indiceActual >= listaContactos.size) {
            indiceActual = 0
        }
    }

    private fun mostrarContactoActual() {
        if (listaContactos.isNotEmpty() && indiceActual < listaContactos.size) {
            val contacto = listaContactos[indiceActual]

            // Usando strings correctamente
            val nombreTexto = "Nombre: ${contacto.nombre}"
            val controlTexto = "No. Control: ${contacto.nocontrol}"
            val indicadorTexto = "${indiceActual + 1} / ${listaContactos.size}"

            // Mostrar los datos en los TextViews
            binding.tvNombreContacto.text = nombreTexto
            binding.tvNoControlContacto.text = controlTexto
            binding.tvIndicador.text = indicadorTexto

            // Habilitar/deshabilitar botones según la posición
            binding.btnAnterior.isEnabled = indiceActual > 0
            binding.btnSiguiente.isEnabled = indiceActual < listaContactos.size - 1
        }
    }

    private fun configurarNavegacion() {
        // Botón Anterior
        binding.btnAnterior.setOnClickListener {
            if (indiceActual > 0) {
                indiceActual--
                mostrarContactoActual()
            }
        }

        // Botón Siguiente
        binding.btnSiguiente.setOnClickListener {
            if (indiceActual < listaContactos.size - 1) {
                indiceActual++
                mostrarContactoActual()
            }
        }
    }

    private fun configurarBotonSalir() {
        binding.btnSalir.setOnClickListener {
            // Regresar a la actividad principal
            finish()
        }
    }
}