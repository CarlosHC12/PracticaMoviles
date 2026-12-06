package com.example.apptest

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apptest.databinding.ActivityListBinding

class ListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityListBinding
    private lateinit var adaptador: GunplaAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_list)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding = ActivityListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAAdir.setOnClickListener {
            startActivity(Intent(this, FormActivity::class.java))
        }

        adaptador = GunplaAdapter(ColeccionGunpla.gunplas) { gunpla -> abrirDetalle(gunpla) }
        binding.listaGunplas.layoutManager = LinearLayoutManager(this)
        binding.listaGunplas.adapter = adaptador
    }

    override fun onResume() {
        super.onResume()
        actualizarLista()
    }

    private fun actualizarLista() {
        adaptador.notifyDataSetChanged()
        binding.txVacio.visibility = if (ColeccionGunpla.gunplas.isEmpty()) View.VISIBLE else View.GONE
    }
    private fun abrirDetalle(gunpla: Gunpla) {
        val intent = Intent(this, DetailsActivity::class.java)
        intent.putExtra(DetailsActivity.EXTRA_ID, gunpla.id)
        startActivity(intent)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.opcion_borrar_todos -> {
                confirmarBorrarTodos()
                true
            }
            R.id.opcion_acerca_de -> {
                mostrarAcercaDe()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun confirmarBorrarTodos() {
        AlertDialog.Builder(this)
            .setTitle(R.string.btn_Borrar_Todos)
            .setMessage(R.string.btn_confirmar_borrar_todos)
            .setPositiveButton(R.string.btn_Borrar_Todos) { _, _ ->
                ColeccionGunpla.Fabrica.borrarTodos()
                actualizarLista()
                Toast.makeText(this, R.string.gunplas_borrados, Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton(R.string.btnCancelar, null)
            .show()
    }

    private fun mostrarAcercaDe() {
        AlertDialog.Builder(this)
            .setTitle(R.string.btn_Acerca_de)
            .setMessage(R.string.btn_Acerca_de_Coleccion)
            .setPositiveButton(R.string.btn_Aceptar, null)
            .show()
    }
}