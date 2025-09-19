package com.example.ejercicio4.Vistas

import com.example.ejercicio4.Presentador.PacientePresenter

class PacienteView: PacienteContract {
    val presentador= PacientePresenter(this)

    fun pedirDatos()
    {
        println("Ingresa tu peso:")
        val peso=readln()!!.toFloat()
        println("Ingresa tu estatura")
        val estatura=readLine()!!.toFloat()
        presentador.CalcularIMC(peso,estatura)
        presentador.CalcularEstadoSalud()
    }

    override fun mostrarIMC(imc: String) {
        println(imc)
    }

    override fun mostrarEstadoSalud(estado: String) {
        println(estado)
    }

}