package com.example.apptest

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.apptest.databinding.ActivityFormBinding

class FormActivity : AppCompatActivity() {

    companion object {
        const val error_obligatorio = "CAMPO OBLIGATORIO"
    }
    private lateinit var binding: ActivityFormBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFormBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btnGuardar.setOnClickListener { guardar() }
        binding.btnCancelar.setOnClickListener { finish() }
    }

    private fun guardar() {
        val modelo = binding.edModelo.text.toString().trim()
        val serie = binding.edSerie.text.toString().trim()

        if (modelo.isEmpty()) {
            binding.edModelo.error = error_obligatorio
            binding.edSerie.requestFocus()
            return
        }
        if (serie.isEmpty()) {
            binding.edModelo.error =  error_obligatorio
            binding.edSerie.requestFocus()
            return
        }
        val grado = binding.spinnerGrado.selectedItem.toString()

        val escala = when (binding.grupoEscala.checkedRadioButtonId) {
            R.id.radio_1100 -> 100f
            R.id.radio_160 -> 60f
            else -> 144f
        }
        val armado = binding.checkLeTengo.isChecked

        ColeccionGunpla.Fabrica.anadir(modelo,serie,grado,escala,armado)
        Toast.makeText(this, "Gunpla guardado", Toast.LENGTH_SHORT).show()
        finish()
    }
}
