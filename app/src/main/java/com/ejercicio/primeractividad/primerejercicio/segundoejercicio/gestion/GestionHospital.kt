package com.ejercicio.primeractividad.primerejercicio.segundoejercicio.gestion

import com.ejercicio.primeractividad.primerejercicio.segundoejercicio.clases.Hospital
import com.ejercicio.primeractividad.primerejercicio.segundoejercicio.clases.Medico
import com.ejercicio.primeractividad.primerejercicio.segundoejercicio.clases.Paciente

class GestionHospital {
    private var hospital: Hospital

    constructor(hospital: Hospital) {
        this.hospital = hospital
    }

    // --- CRUD MÉDICOS ---
    fun agregarMedico(medico: Medico) {
        val existe = hospital.medicos.any {
            it.identificacion == medico.identificacion ||
                    it.numeroLicencia == medico.numeroLicencia ||
                    it.email.equals(medico.email, ignoreCase = true)
        }

        if (existe) {
            println("No se puede agregar. Ya existe un medico con esa identificación, licencia o correo.")
        } else {
            hospital.medicos.add(medico)
            println("Medico agregado correctamente: ${medico.nombreCompleto}")
        }
    }

    fun obtenerMedico(id: String): Medico? {
        return hospital.medicos.find { it.identificacion == id }
    }

    fun actualizarMedico(id: String, medicoActualizado: Medico): Boolean {
        val index = hospital.medicos.indexOfFirst { it.identificacion == id }
        return if (index != -1) {
            hospital.medicos[index] = medicoActualizado
            true
        } else {
            false
        }
    }

    fun eliminarMedico(id: String): Boolean {
        return hospital.medicos.removeIf { it.identificacion == id }
    }

    fun asignarPacienteAMedico(idMedico: String, idPaciente: String): Boolean {
        val medico = hospital.medicos.find { it.identificacion == idMedico }
        val paciente = hospital.pacientes.find { it.identificacion == idPaciente }

        return if (medico != null && paciente != null) {
            if (medico.pacientesAsignados.any { it.identificacion == idPaciente }) {
                println("El paciente ya está asignado a este medico.")
                false
            } else {
                medico.pacientesAsignados.add(paciente)
                println("Paciente ${paciente.nombreCompleto} asignado al médico ${medico.nombreCompleto}.")
                true
            }
        } else {
            println("Medico o paciente no encontrado.")
            false
        }
    }

    fun listarPacientesDeMedico(idMedico: String) {
        val medico = hospital.medicos.find { it.identificacion == idMedico }
        if (medico != null) {
            println("\nPacientes de ${medico.nombreCompleto}:")
            if (medico.pacientesAsignados.isEmpty()) {
                println("No tiene pacientes asignados.")
            } else {
                medico.pacientesAsignados.forEach {
                    println("${it.identificacion} - ${it.nombreCompleto} - ${it.telefono}")
                }
            }
        } else {
            println("Medico no encontrado.")
        }
    }

    // --- CRUD PACIENTES ---
    fun agregarPaciente(paciente: Paciente) {

        val existe = hospital.pacientes.any {
            it.identificacion == paciente.identificacion ||
                    it.email.equals(paciente.email, ignoreCase = true)
        }

        if (existe) {
            println("No se puede agregar. Ya existe un paciente con esa identificacion o correo.")
        } else {
            hospital.pacientes.add(paciente)
            println("Paciente agregado correctamente: ${paciente.nombreCompleto}")
        }
    }

    fun obtenerPaciente(id: String): Paciente? {
        return hospital.pacientes.find { it.identificacion == id }
    }

    fun actualizarPaciente(id: String, pacienteActualizado: Paciente): Boolean {
        val index = hospital.pacientes.indexOfFirst { it.identificacion == id }
        return if (index != -1) {
            hospital.pacientes[index] = pacienteActualizado
            true
        } else {
            false
        }
    }

    fun eliminarPaciente(id: String): Boolean {
        return hospital.pacientes.removeIf { it.identificacion == id }
    }

    // --- FUNCIONALIDADES EXTRA ---
    fun totalSalarios(): Double {
        return hospital.medicos.sumOf { it.salario }
    }

    fun totalSalariosPorEspecialidad(): Map<String, Double> {
        return hospital.medicos.groupBy { it.especialidad }
            .mapValues { (_, medicos) -> medicos.sumOf { it.salario } }
    }

    fun porcentajePacientesPorGenero(): Map<String, Double> {
        val total = hospital.pacientes.size.toDouble()
        return hospital.pacientes.groupBy { it.genero }
            .mapValues { (_, lista) -> (lista.size / total) * 100 }
    }

    fun cantidadMedicosPorEspecialidad(): Map<String, Int> {
        return hospital.medicos.groupBy { it.especialidad }
            .mapValues { (_, lista) -> lista.size }
    }

    fun medicoMasAntiguo(): Medico? {
        return hospital.medicos.minByOrNull { it.anioIngreso }
    }
}
