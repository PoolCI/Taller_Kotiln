package com.ejercicio.primeractividad.primerejercicio.segundoejercicio.clases

open class Persona {
    var nombreCompleto: String
    var identificacion: String
    var genero: String
    var email: String

    constructor(nombreCompleto: String, identificacion: String, genero: String, email: String) {
        this.nombreCompleto = nombreCompleto
        this.identificacion = identificacion
        this.genero = genero
        this.email = email
    }
}