package com.example.ejercicio4.Presentador

import com.example.ejercicio4.Modelo.PacienteModel
import com.example.ejercicio4.Vistas.PacienteContract

class PacientePresenter(val vista: PacienteContract) {
    val modelo= PacienteModel()
    fun CalcularIMC(peso:Float,estatura: Float)
    {
        val imc=modelo.CalcularImc(peso,estatura)
        vista.mostrarIMC(imc)
    }
    fun CalcularEstadoSalud()
    {
        val estado=modelo.calcularEstadoSalud()
        vista.mostrarEstadoSalud(estado)
    }
}