package com.example

import android.R

class Agenda {
    private val contactos = mutableListOf<Contacto>()

    fun agregarContacto(nombre: String, telefono: String) {
        val contacto = Contacto(nombre, telefono)
        contactos.add(contacto)
    }

    fun mostrarContactos() {
        if (contactos.isEmpty()) {
            println("No existen contactos en la agenda.")
        } else {
            for (i in 0 until contactos.size) {
                println("${i + 1}. ${contactos[i].nombre} - ${contactos[i].telefono}")
            }
        }
    }

    fun buscarContacto(nombre: String): Contacto {
        for (contacto in contactos) {
            if (contacto.nombre == nombre) {
                return contacto
            }
        }
        return Contacto ("","")
    }
}