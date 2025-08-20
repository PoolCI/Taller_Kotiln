package com.ejercicio.primeractividad.primerejercicio.segundoejercicio.main

import com.ejercicio.primeractividad.primerejercicio.segundoejercicio.clases.Direccion
import com.ejercicio.primeractividad.primerejercicio.segundoejercicio.clases.Hospital
import com.ejercicio.primeractividad.primerejercicio.segundoejercicio.clases.Medico
import com.ejercicio.primeractividad.primerejercicio.segundoejercicio.clases.Paciente
import com.ejercicio.primeractividad.primerejercicio.segundoejercicio.gestion.GestionHospital

import java.util.Scanner


fun main() {
    val sc = Scanner(System.`in`)

    val direccionHospital = Direccion("Calle 10", "123", "Centro", "Bogotá", "110111")
    val hospital = Hospital("Hospital Central", "900123456-7", direccionHospital)
    val gestion = GestionHospital(hospital)

    var opcion: Int

    do {
        println("\n========= MENU HOSPITAL =========")
        println("1. Agregar medico")
        println("2. Listar medicos")
        println("3. Actualizar medico")
        println("4. Eliminar medico")
        println("5. Agregar paciente")
        println("6. Listar pacientes")
        println("7. Actualizar paciente")
        println("8. Eliminar paciente")
        println("9. Calcular total de salarios")
        println("10. Calcular salarios por especialidad")
        println("11. Ver porcentaje de pacientes por genero")
        println("12. Ver cantidad de medicos por especialidad")
        println("13. Medico con mas antigüedad")
        println("14. Asignar paciente a medico")
        println("15. Listar pacientes de un medico")
        println("0. Salir")
        print("Seleccione una opcion: ")

        opcion = sc.nextInt()
        sc.nextLine() // limpiar buffer

        when (opcion) {
            // ===================== MÉDICOS =====================
            1 -> { // Agregar
                println("\n--- Agregar Medico ---")
                print("Nombre completo: ")
                val nombre = sc.nextLine()
                print("Identificacion: ")
                val id = sc.nextLine()
                print("Genero (M/F): ")
                val genero = sc.nextLine()
                print("Email: ")
                val email = sc.nextLine()
                print("Numero de licencia: ")
                val licencia = sc.nextLine()
                print("Especialidad: ")
                val especialidad = sc.nextLine()
                print("Año de ingreso: ")
                val anio = sc.nextInt()
                print("Salario: ")
                val salario = sc.nextDouble()
                sc.nextLine()

                val medico = Medico(nombre, id, genero, email, licencia, especialidad, anio, salario)
                gestion.agregarMedico(medico)
                println("Medico agregado correctamente.")
            }
            2 -> { // Listar
                println("\n--- Lista de Medicos ---")
                if (hospital.medicos.isEmpty()) {
                    println("No hay medicos registrados.")
                } else {
                    hospital.medicos.forEach {
                        println("${it.identificacion} - ${it.nombreCompleto} - ${it.especialidad} (${it.anioIngreso})")
                    }
                }
            }
            3 -> { // Actualizar
                println("\n--- Actualizar Medico ---")
                print("Ingrese identificación del medico: ")
                val id = sc.nextLine()
                val medico = gestion.obtenerMedico(id)
                if (medico != null) {
                    println("Ingrese nuevo nombre:")
                    val nombre = sc.nextLine().ifBlank { medico.nombreCompleto }
                    println("Ingrese nuevo genero:")
                    val genero = sc.nextLine().ifBlank { medico.genero }
                    println("Ingrese nuevo email:")
                    val email = sc.nextLine().ifBlank { medico.email }
                    println("Ingrese nueva licencia:")
                    val licencia = sc.nextLine().ifBlank { medico.numeroLicencia }
                    println("Ingrese nueva especialidad:")
                    val especialidad = sc.nextLine().ifBlank { medico.especialidad }
                    println("Ingrese nuevo año de ingreso:")
                    val anio = sc.nextLine()
                    if (anio.isNotBlank()) medico.anioIngreso = anio.toInt()
                    println("Ingrese nuevo salario:")
                    val salario = sc.nextLine()
                    if (salario.isNotBlank()) medico.salario = salario.toDouble()
                    sc.nextLine()

                    val medicoActualizado = Medico(nombre, id, genero, email, licencia, especialidad, anio.toInt(), salario.toDouble())
                    val actualizado = gestion.actualizarMedico(id, medicoActualizado)
                    if (actualizado) println("Medico actualizado.") else println("Medico no actualizado.")
                } else {
                    println("Medico no encontrado.")
                }
            }
            4 -> { // Eliminar
                println("\n--- Eliminar Medico ---")
                print("Ingrese identificación del medico: ")
                val id = sc.nextLine()
                val eliminado = gestion.eliminarMedico(id)
                if (eliminado) println("Medico eliminado.") else println("Medico no encontrado.")
            }

            // ===================== PACIENTES =====================
            5 -> { // Agregar
                println("\n--- Agregar Paciente ---")
                print("Nombre completo: ")
                val nombre = sc.nextLine()
                print("Identificacion: ")
                val id = sc.nextLine()
                print("Genero (M/F): ")
                val genero = sc.nextLine()
                print("Email: ")
                val email = sc.nextLine()
                print("Telefono: ")
                val tel = sc.nextLine()

                println("\n--- Direccion del paciente ---")
                print("Calle: ")
                val calle = sc.nextLine()
                print("Numero: ")
                val numero = sc.nextLine()
                print("Barrio: ")
                val barrio = sc.nextLine()
                print("Ciudad: ")
                val ciudad = sc.nextLine()
                print("Codigo postal: ")
                val postal = sc.nextLine()

                val direccion = Direccion(calle, numero, barrio, ciudad, postal)
                val paciente = Paciente(nombre, id, genero, email, tel, direccion)
                gestion.agregarPaciente(paciente)
                println("Paciente agregado correctamente.")
            }
            6 -> { // Listar
                println("\n--- Lista de Pacientes ---")
                if (hospital.pacientes.isEmpty()) {
                    println("No hay pacientes registrados.")
                } else {
                    hospital.pacientes.forEach {
                        println("${it.identificacion} - ${it.nombreCompleto} - ${it.genero} - ${it.telefono}")
                    }
                }
            }
            7 -> { // Actualizar
                println("\n--- Actualizar Paciente ---")
                print("Ingrese identificacion del paciente: ")
                val id = sc.nextLine()
                val paciente = gestion.obtenerPaciente(id)
                if (paciente != null) {
                    println("Ingrese nuevo nombre:")
                    val nombre = sc.nextLine().ifBlank { paciente.nombreCompleto }
                    println("Ingrese nuevo genero:")
                    val genero = sc.nextLine().ifBlank { paciente.genero }
                    println("Ingrese nuevo email:")
                    val email = sc.nextLine().ifBlank { paciente.email }
                    println("Ingrese nuevo telefono:")
                    val telefono = sc.nextLine().ifBlank { paciente.telefono }
                    println("Ingrese nueva direccion:")
                    val direccion = paciente.direccion

                    val pacienteActualizado = Paciente(nombre, id, genero, email, telefono, direccion)
                    val actualizado = gestion.actualizarPaciente(id, pacienteActualizado)

                    if (actualizado) println("Paciente actualizado correctamente.") else println("paciente no actualizado.")
                } else {
                    println("Paciente no encontrado.")
                }
            }
            8 -> { // Eliminar
                println("\n--- Eliminar Paciente ---")
                print("Ingrese identificacion del paciente: ")
                val id = sc.nextLine()
                val eliminado = gestion.eliminarPaciente(id)
                if (eliminado) println("Paciente eliminado.") else println("Paciente no encontrado.")
            }

            // ===================== REPORTES =====================
            9 -> println("\nTotal salarios: ${gestion.totalSalarios()}")
            10 -> {
                println("\nTotal salarios por especialidad:")
                gestion.totalSalariosPorEspecialidad().forEach { (esp, total) ->
                    println("$esp -> $total")
                }
            }
            11 -> {
                println("\nPorcentaje de pacientes por genero:")
                gestion.porcentajePacientesPorGenero().forEach { (gen, porc) ->
                    println("$gen -> ${"%.2f".format(porc)}%")
                }
            }
            12 -> {
                println("\nCantidad de medicos por especialidad:")
                gestion.cantidadMedicosPorEspecialidad().forEach { (esp, cant) ->
                    println("$esp -> $cant")
                }
            }
            13 -> {
                val masAntiguo = gestion.medicoMasAntiguo()
                if (masAntiguo != null) {
                    println("\nMedico mas antiguo: ${masAntiguo.nombreCompleto} - ${masAntiguo.especialidad} (${masAntiguo.anioIngreso})")
                } else {
                    println("No hay medicos registrados.")
                }
            }

            14 -> {
                println("\n--- Asignar Paciente a Médico ---")
                print("Ingrese identificacion del medico: ")
                val idMedico = sc.nextLine()
                print("Ingrese identificacion del paciente: ")
                val idPaciente = sc.nextLine()

                val asignado = gestion.asignarPacienteAMedico(idMedico, idPaciente)
                if (!asignado) {
                    println("No se pudo asignar el paciente al medico.")
                }
            }

            15 -> {
                println("\n--- Listar pacientes de un médico ---")
                print("Ingrese identificación del medico: ")
                val idMedico = sc.nextLine()
                gestion.listarPacientesDeMedico(idMedico)

            }

            0 -> println("Saliendo del sistema...")
            else -> println("Opcion invalida, intente de nuevo.")
        }
    } while (opcion != 0)
}

