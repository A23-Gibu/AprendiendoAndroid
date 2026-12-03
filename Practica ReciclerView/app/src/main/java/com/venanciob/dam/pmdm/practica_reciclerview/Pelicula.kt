package com.venanciob.dam.pmdm.practica_reciclerview

data class Pelicula(
    val titulo: String,
    val director: String,
    val anio: Int,
    var vista: Boolean = false // 'var' porque cambiará al pulsar sobre ella
)

