package com.example.apptest

object ColeccionGunpla {
    val gunplas = mutableListOf(
        Gunpla(1, "RX-78-2 Gundam", "Mobile Suit Gundam", "HG", 144f, true),
        Gunpla(2, "Strike Freedom", "Gundam SEED Destiny", "MG", 100f, false),
        Gunpla(3, "Unicorn Gundam", "Gundam Unicorn", "PG", 60f, true)
    )
    private var ultimoId = gunplas.size


    object Fabrica {
        fun anadir(modelo: String, serie: String, grado: String,escala: Float, armado: Boolean) {
            ultimoId++
            gunplas.add(Gunpla(ultimoId, modelo, serie, grado, escala, armado))
        }
        fun buscar(id: Int): Gunpla? = gunplas.find { it.id == id }
        fun borrar(id: Int) {
            gunplas.removeAll { it.id == id }
        }
        fun borrarTodos() {
            gunplas.clear()
        }
    }
}

