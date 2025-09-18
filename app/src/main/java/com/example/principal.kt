package com.example

fun main ()
{
    val agenda = Agenda()

    while (true) {
        println("Mi Agendita")
        println("1. Aniadir nuevo contacto")
        println("2. Mostrar todos los contactos")
        println("3. Buscar contacto")
        println("4. Salir")
        print("Elige una opcion: ")

        val opcion = readLine()

        when (opcion) {
            "1" -> {
                print("Ingresa el nombre: ")
                val nombre = readLine()
                print("Ingresa el telefono: ")
                val telefono = readLine()
                agenda.agregarContacto(nombre.toString(), telefono.toString())
            }

            "2" -> {
                agenda.mostrarContactos()
            }

            "3" -> {
                print("Ingresa el nombre a buscar: ")
                val nombreBuscar = readLine()
                val contacto = agenda.buscarContacto(nombreBuscar.toString())

                if (contacto != null) {
                    println("${contacto.nombre} - ${contacto.telefono}")
                } else {
                    println("No se encontró el contacto")
                }
            }

            "4" -> {
                break
            }
        }
    }
}