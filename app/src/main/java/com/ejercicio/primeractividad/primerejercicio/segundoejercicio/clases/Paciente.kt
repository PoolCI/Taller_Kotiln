package com.ejercicio.primeractividad.primerejercicio.segundoejercicio.clases

class Paciente : Persona {
    var telefono: String
    var direccion: Direccion

    constructor(nombreCompleto: String, identificacion: String, genero: String, email: String, telefono: String, direccion: Direccion)
            : super(nombreCompleto, identificacion, genero, email) {
        this.telefono = telefono
        this.direccion = direccion
    }
}