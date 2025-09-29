package org.example.app

import kotlinx.coroutines.*
import kotlin.system.exitProcess
//tuve que utilizar kotlinx si o si para poder usar los delay, configurar dependencias en build.gradle.kts

fun main() = runBlocking {
    println("=== SISTEMA BOOKSMART ===")

    val gestor = GestorPrestamo
    val seleccion = mutableListOf<Libro>()
    var tipoUsuario = ""

    while (true) {
        println(
            """"
        1. Mostrar catálogo
        2. Seleccionar libros a comprar o solicitar
        3. Calcular valores
        4. Solicitar Libros
        5. Mostrar resumen
        6. Salir
        Selecciona una opción:
        """.trimIndent()
        )

        when (readLine()?.toIntOrNull()) {
            1 ->gestor.mostrarLibros()

            2 -> {println("Ingrese los números de los libros separados por coma (ej: 1,3,5):")
                val input = readLine().orEmpty()
                val indices = input.split(",").mapNotNull { it.trim().toIntOrNull() }
                seleccion.clear()
                indices.forEach { idx ->
                    if (idx in gestor.catalogo.indices) {
                        seleccion.add(gestor.catalogo[idx])
                    }
                }
                println("Seleccionaste ${seleccion.size} libro(s):")
                seleccion.forEach { println(" - ${it.titulo}") }
            }
            3 -> {println("Tipo de usuario (estudiante / docente / externo):")
                tipoUsuario = readLine().orEmpty().lowercase()
                val subtotal = seleccion.sumOf { it.precioBase }
                val descuento = when (tipoUsuario) {
                    "docente" -> subtotal * 0.15
                    "estudiante" -> subtotal * 0.10
                    "externo" -> subtotal * 0.0
                    else -> 0.0
                }
                val multa = 0.0
                println("Subtotal: $${subtotal}")
                println("Descuento (${tipoUsuario}): -$${descuento.toInt()}")
                println("Multa: $${multa}")
                println("Total: $${subtotal - descuento + multa}")
            }
            4 -> {println("**************************\nProcesando solicitud de préstamo...")
                var estado: EstadoPrestamo = EstadoPrestamo.Pendiente
                println("**************************\nEstado inicial: Pendiente")
                // delay de estado
                delay(3000)
                estado = if (seleccion.isNotEmpty()) {
                    EstadoPrestamo.EnPrestamo
                } else { //aqui se cae el sistema, me falta manejar este error
                    EstadoPrestamo.Error("No hay libros seleccionados.")
                }
                when (estado) {
                    is EstadoPrestamo.EnPrestamo -> println(" **************************\nEstado: En préstamo. Solicitud procesada correctamente\n**************************")
                    is EstadoPrestamo.Error -> println(" Error: ${(estado as EstadoPrestamo.Error).mensaje}")
                    else -> println("Estado inesperado.")
                }
            }
            5 -> {println("**************************\n=== RESUMEN DEL PRÉSTAMO ===")
                seleccion.forEach {
                    println(" - ${it.titulo} ($${it.precioBase})")
                }
                val subtotal = seleccion.sumOf { it.precioBase }
                val descuento = when (tipoUsuario) {
                    "docente" -> subtotal * 0.15
                    "estudiante" -> subtotal * 0.10
                    "externo" -> subtotal * 0.0
                    else -> 0.0
                }
                val multa = 0.0
                val total = subtotal - descuento + multa
                println("Subtotal: $${subtotal}")
                println("Descuento: -$${descuento.toInt()}")
                println("Multa: $${multa}")
                println("TOTAL: $${total.toInt()}\n**************************")
            }
            6 -> {println("Saliendo del sistema...")
                  exitProcess(0)
            }
            else -> println("Opción inválida.")
        }
    }
}


