package org.example.app

object GestorPrestamo {

    val libro1 = LibroFisico("El Quijote", "Cervantes", 12000, 15,true)
    val libro2 = LibroFisico("1984", "George Orwell", 10000, 10, true)
    val libro3 = LibroFisico("Don Juan", "Zorrilla", 8000, 20, false)
    val libro4 = LibroDigital("Clean Code", "Robert C. Martin", 15000, 5, false)
    val libro5 = LibroDigital("El libro sin tinta", "El Bromas", 18000, 0, true)
    val libro6 = LibroDigital("Effective Java", "Joshua Bloch", 16000, 10, false)

    val catalogo = listOf(libro1, libro2, libro3, libro4, libro5, libro6)


    fun mostrarLibros() {
        println("Catalogo disponible")
        var contador = 1

        for (i in catalogo) {
        println("$contador ${i.describir()}")
        contador++

        }
    }
}