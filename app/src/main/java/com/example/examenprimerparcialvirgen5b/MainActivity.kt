package com.example.examenprimerparcialvirgen5b

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.examenprimerparcialvirgen5b.databinding.ActivityMainBinding
import kotlin.collections.ArrayList


class MainActivity : AppCompatActivity() {

    // View Binding
    private lateinit var binding: ActivityMainBinding

    // ArrayList para almacenar los contactos
    private val listaContactos = ArrayList<Agenda>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configurar View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar los listeners de los botones
        configurarBotones()

        // Actualizar contador inicial
        actualizarContador()
    }

    private fun configurarBotones() {
        // Botón Agregar contacto
        binding.btnAgregar.setOnClickListener {
            agregarContacto()
        }

        // Botón Ver agenda
        binding.btnVerAgenda.setOnClickListener {
            verAgenda()
        }
    }

    private fun agregarContacto() {
        // Obtener el texto de los campos
        val nombre = binding.etNombreCompleto.text.toString().trim()
        val noControl = binding.etNoControl.text.toString().trim()

        // Validar que los campos no estén vacíos
        if (nombre.isEmpty()) {
            binding.etNombreCompleto.error = "El nombre es obligatorio"
            binding.etNombreCompleto.requestFocus()
            return
        }

        if (noControl.isEmpty()) {
            binding.etNoControl.error = "El número de control es obligatorio"
            binding.etNoControl.requestFocus()
            return
        }

        // Crear nuevo contacto y agregarlo a la lista
        val nuevoContacto = Agenda(nombre, noControl)
        listaContactos.add(nuevoContacto)

        // Limpiar los campos
        binding.etNombreCompleto.text.clear()
        binding.etNoControl.text.clear()

        // Actualizar contador
        actualizarContador()

        // Mostrar mensaje de confirmación
        Toast.makeText(this, "Contacto agregado correctamente", Toast.LENGTH_SHORT).show()
    }

    private fun verAgenda() {
        // Validar que haya contactos en la lista
        if (listaContactos.isEmpty()) {
            Toast.makeText(this, "No hay contactos para mostrar", Toast.LENGTH_SHORT).show()
            return
        }

        private fun verAgenda() {
            // Validar que haya contactos en la lista
            if (listaContactos.isEmpty()) {
                Toast.makeText(this, "No hay contactos para mostrar", Toast.LENGTH_SHORT).show()
                return
            }

            // Obtener el número de control a buscar
            val controlABuscar = binding.etBuscarControl.text.toString().trim()

            var indiceAMostrar = listaContactos.size - 1 // Por defecto el último

            // Si escribió algo, buscar por número de control
            if (controlABuscar.isNotEmpty()) {
                val indiceEncontrado = listaContactos.indexOfFirst {
                    it.nocontrol.equals(controlABuscar, ignoreCase = true)
                }

                if (indiceEncontrado != -1) {
                    // Encontrado: mostrar ese contacto
                    indiceAMostrar = indiceEncontrado
                    binding.etBuscarControl.text.clear()
                } else {
                    // No encontrado: mostrar mensaje y no hacer nada
                    Toast.makeText(
                        this,
                        "No se encontró contacto con No. Control: $controlABuscar",
                        Toast.LENGTH_LONG
                    ).show()
                    return
                }
            }

            // Crear Intent para la segunda actividad
            val intent = Intent(this, MainActivityDetalles::class.java)

            // Pasar toda la lista y el índice a mostrar
            intent.putExtra("contactos", listaContactos)
            intent.putExtra("indice_actual", indiceAMostrar)

            // Lanzar la actividad
            startActivity(intent)
        }

        private fun actualizarContador() {
            binding.tvContadorContactos.text = "Contactos agregados: ${listaContactos.size}"
        }
    }
}