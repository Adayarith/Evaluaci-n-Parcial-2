package com.example.variables93

/**
 * Project: Variables93
 * From: com.example.variables93
 * Created by: alvar
 * On: 23/06/2026
 * All rights reserved: 2026
 */



fun main() {
    val participantes = mutableListOf<String>()
    val puntos = mutableListOf<Int>()

    do {
         mostrarMenu()
        val opcion = readln().toIntOrNull() ?: 0

        when (opcion) {
            1 -> registrarParticipante(participantes, puntos)
            2 -> registrarPuntos(participantes, puntos)
            3 -> consultarParticipante(participantes, puntos)
            4 -> mostrarEstadisticas(participantes, puntos)
            5 -> {
                print("¿Está seguro de salir? (S/N): ")
                val respuesta = readln()

                if (respuesta.uppercase() == "S") {
                    println("Programa finalizado.")
                    return
                }
            }

            else -> println("Opción inválida")
        }

    } while (true)
}

fun mostrarMenu() {
    println("\n===== SISTEMA DE REGISTRO DE PARTICIPANTES DE UN TORNEO =====")
    println("1. Registrar participante")
    println("2. Registrar puntos")
    println("3. Consultar participante")
    println("4. Mostrar estadísticas")
    println("5. Finalizar")
    print("Seleccione una opción: ")
}

fun registrarParticipante(
    participantes: MutableList<String>,
    puntos: MutableList<Int>
) {
    print("Ingrese nombre del participante: ")
    val nombre = readln()

    if (nombre.isEmpty()) {
        println("El nombre no puede estar vacío")
        return
    }

    if (participantes.contains(nombre)) {
        println("El participante ya existe")
        return
    }

    participantes.add(nombre)
    puntos.add(0)

    println("Participante registrado correctamente")
}

fun registrarPuntos(
    participantes: MutableList<String>,
    puntos: MutableList<Int>
) {
    print("Nombre del participante: ")
    val nombre = readln()
    val indice = participantes.indexOf(nombre)

    if (indice == -1) {
        println("Participante no encontrado")
        return
    }

    print("Ingrese puntos a agregar: ")
    val nuevosPuntos = readln().toIntOrNull() ?: -1

    if (nuevosPuntos <= 0) {
        println("Los puntos deben ser mayores a 0")
        return
    }

    puntos[indice] += nuevosPuntos

    println("Puntos registrados correctamente")
}

fun consultarParticipante(
    participantes: MutableList<String>,
    puntos: MutableList<Int>
) {
    print("Ingrese nombre del participante: ")
    val nombre = readln()

    val indice = participantes.indexOf(nombre)

    if (indice == -1) {
        println("Participante no encontrado")
        return
    }

    val totalPuntos = puntos[indice]

    println("\n=== INFORMACIÓN ===")
    println("Nombre: ${participantes[indice]}")
    println("Puntos: $totalPuntos")
    println("Categoría: ${obtenerCategoria(totalPuntos)}")
}

fun mostrarEstadisticas(
    participantes: MutableList<String>,
    puntos: MutableList<Int>
) {
    if (participantes.isEmpty()) {
        println("No hay participantes registrados")
        return
    }

    val totalParticipantes = participantes.size
    val totalPuntos = puntos.sum()
    val promedio = totalPuntos.toDouble() / totalParticipantes

    val maxPuntos = puntos.maxOrNull() ?: 0
    val minPuntos = puntos.minOrNull() ?: 0

    val indiceMax = puntos.indexOf(maxPuntos)
    val indiceMin = puntos.indexOf(minPuntos)

    var leyenda = 0
    var experto = 0
    var competidor = 0
    var novato = 0

    for (p in puntos) {
        when {
            p >= 1000 -> leyenda++
            p >= 500 -> experto++
            p >= 200 -> competidor++
            else -> novato++
        }
    }

    println("\n===== ESTADÍSTICAS =====")
    println("Total participantes: $totalParticipantes")
    println("Total puntos del torneo: $totalPuntos")
    println("Promedio de puntos: $promedio")
    println("Mayor puntaje: ${participantes[indiceMax]} ($maxPuntos)")
    println("Menor puntaje: ${participantes[indiceMin]} ($minPuntos)")

    println("\nParticipantes por categoría:")
    println("Leyenda: $leyenda")
    println("Experto: $experto")
    println("Competidor: $competidor")
    println("Novato: $novato")
}

fun obtenerCategoria(puntos: Int): String {
    return when {
        puntos >= 1000 -> "Leyenda"
        puntos >= 500 -> "Experto"
        puntos >= 200 -> "Competidor"
        else -> "Novato"
    }
}