package org.example.app

class LibroDigital( titulo:String,
                    autor:String,
                    precioBase: Int,
                    diasPrestamo: Int,
                    val restriccion: Boolean): Libro(titulo,
                                                autor,
                                                precioBase,
                                                diasPrestamo) {
    constructor( titulo:String,
                 autor:String,
                 precioBase: Int,
                 diasPrestamo: Int): this(titulo,
                                          autor,
                                          precioBase,
                                          diasPrestamo,
                                          false) {

                 }
    override fun describir(): String {
        if (restriccion) {
            println("Libro con restriccion de descarga por edad")
        }else{
            println("Libro sin restriciones")
        }
        return super.describir() + " - " +
                titulo + " - " +
                autor + " - " +
                precioBase + " - " +
                diasPrestamo + " - " +
                restriccion + "\n*****************************"
    }

}