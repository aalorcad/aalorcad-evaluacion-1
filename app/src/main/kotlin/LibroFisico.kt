package org.example.app

class LibroFisico(titulo:String,
                  autor:String,
                  precioBase: Int,
                  diasPrestamo: Int,
                  val tipoFisico: Boolean): Libro(titulo,
                                              autor,
                                              precioBase,
                                              diasPrestamo) {

    constructor(titulo:String,
                autor:String,
                precioBase: Int,
                diasPrestamo: Int) : this(titulo,
                                          autor,
                                          precioBase,
                                          diasPrestamo,
                                          true
    )

    override fun describir(): String {
            if (tipoFisico) {
                println("Libro Fisico Prestamo Limitado")
                }else{
                    println("Libro Fisico no disponible")
                }

        return super.describir() + " - " +
                titulo + " - " +
                autor + " - " +
                precioBase + " - " +
                diasPrestamo + " - " +
                tipoFisico + "\n *****************************"


        }
    }




