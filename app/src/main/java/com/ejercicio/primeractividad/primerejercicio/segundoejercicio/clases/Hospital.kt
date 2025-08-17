package com.ejercicio.primeractividad.primerejercicio.segundoejercicio.clases

class Hospital {
    var nombre: String
    var nit: String
    var direccion: Direccion
    val medicos: MutableList<Medico> = mutableListOf()
    val pacientes: MutableList<Paciente> = mutableListOf()

    constructor(nombre: String, nit: String, direccion: Direccion) {
        this.nombre = nombre
        this.nit = nit
        this.direccion = direccion
    }
}