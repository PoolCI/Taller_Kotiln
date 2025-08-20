package com.ejercicio.primeractividad.primerejercicio.segundoejercicio.clases

class Medico : Persona {
    var numeroLicencia: String
    var especialidad: String
    var anioIngreso: Int
    var salario: Double

    val pacientesAsignados: MutableList<Paciente> = mutableListOf()

    constructor(nombreCompleto: String, identificacion: String, genero: String, email: String,
                numeroLicencia: String, especialidad: String, anioIngreso: Int, salario: Double)
            : super(nombreCompleto, identificacion, genero, email) {
        this.numeroLicencia = numeroLicencia
        this.especialidad = especialidad
        this.anioIngreso = anioIngreso
        this.salario = salario
    }
}