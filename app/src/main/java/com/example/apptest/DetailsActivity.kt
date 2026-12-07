package com.example.apptest

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.apptest.databinding.ActivityDetailsBinding
import java.util.Locale

class DetailsActivity : AppCompatActivity() {
    companion object{
        const val EXTRA_ID = "id_gunpla"
    }
    private lateinit var binding: ActivityDetailsBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_details)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding = ActivityDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val id = intent.getIntExtra(EXTRA_ID, -1)
        val gunpla = ColeccionGunpla.Fabrica.buscar(id)
        if (gunpla == null) {
            finish()
            return
        }
        binding.txModelo.text = gunpla.modelo
        binding.txSerie.text = gunpla.serie
        binding.txGrado.text = gunpla.grado
        binding.txEscala.text = getString(R.string.escala_formato, gunpla.escala.toInt())
        binding.txArmado.text = getString(if (gunpla.armado) R.string.armado else R.string.no_armado)

        binding.btBorrar.setOnClickListener { confirmarBorrado(gunpla) }
    }


    private fun confirmarBorrado(gunpla: Gunpla) {
        AlertDialog.Builder(this)
            .setTitle(R.string.btn_Borrar)
            .setMessage(R.string.btn_confirmar_borrar)
            .setPositiveButton(R.string.btn_Borrar) { _, _ ->
                ColeccionGunpla.Fabrica.borrar(gunpla.id)
                Toast.makeText(this, R.string.tv_Gunpla_Borrado, Toast.LENGTH_SHORT).show()
                finish()
            }
            .setNegativeButton(R.string.btnCancelar, null)
            .show()
    }
}