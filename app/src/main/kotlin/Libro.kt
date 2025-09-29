package org.example.app

open class Libro (val titulo:String, val autor:String, val precioBase: Int,  var diasPrestamo: Int) {
//es necesario algun atributo de stock para poder realcionar los estados de prestamo.
    open fun describir():String{
        return "Libro $titulo - $autor -$$precioBase - $diasPrestamo"
    }
}