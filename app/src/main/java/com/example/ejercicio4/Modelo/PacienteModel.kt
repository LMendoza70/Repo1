package com.example.ejercicio4.Modelo

class PacienteModel {

    var imc:Float=0.0f

    fun CalcularImc(peso:Float,estatura:Float): String
    {
        imc=peso/(estatura*estatura)
        return "Tu imc es: $imc"
    }

    fun calcularEstadoSalud():String
    {
        return when{
            imc<18.5->"Estas desnutrido"
            imc<25 ->"Tu peso es normal"
            imc<30->"Tienes sobrepeso"
            imc<35->"Estas con problemas de obesidad"
            else ->"Ve al médico, puedes sufrir un infarto"
        }
    }

}