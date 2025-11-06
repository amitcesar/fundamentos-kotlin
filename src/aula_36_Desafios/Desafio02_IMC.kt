package aula_36_Desafios

import aula_36_Desafios.ClassifyIMC.Companion.generateClassIMC
import kotlin.math.pow

/*
DESCRIÇÃO DO DESAFIO 02 - CALCULO DE IMC

Neste desafio, você será encarregado de desenvolver uma aplicação em Kotlin  que calcula o
Índice de Massa Corporal (IMC) de um usuário a partir dos dados fornecidos de peso e altura.
O Objetivo é criar uma aplicação interativa, onde o usuário poderá inserir seu peso (em quilogramas)
e altura (em metros) e, em seguida, receberá seu IMC juntamente com uma classificação de acordo com os.
padrões da Organização Mundial da Saúde (OMS).

REQUISITOS

ENTRADA DE DADOS:

- O usuário deve poder inserir seu peso em quilogramas (kg).
- O usuário deve poder inserir sua altura em metros (m).

PROCESSAMENTO:

1) Cálculo do IMC:

A fórmula para calcular o IMC é:
    IMC = peso / (altura ˆ 2)

2) Classificação do IMC:

O IMC calculado deve ser classificado conforme os critérios da OMS:
    - Abaixo de 18.5: Abaixo do peso
    - Entre 18.5 e 24.9: Peso normal
    - Entre 25 e 29.9: Sobrepeso
    - Entre 30 e 34.9: Obesidade Grau I
    - Entre 35 e 39.9: Obesidade Grau II
    - Acima de 40: Obesidade Grau III

SAÍDA DE DADOS:

A aplicação deve validar as entradas do usuário, garantindo que peso e altura sejam números positivos
e plausíveis. Retornar visualmente a classificação de forma simples e intuitiva.

EXEMPLO DE FUNCIONAMENTO

- O usuário insere o peso 80 (kg).
- O usuário insere a altura 1.75 (m).
- A aplicação calcula o IMC: 80 / (1,75 ˆ 2) = 26,12.
- Como 26,12 esté entre 18.5 e 24.9, a aplicação informa que a classificação é "Sobrepeso".


 */


fun calcularIMC(weight: Double, height: Double): Double {
    return weight / height.pow(2)
}
fun validateWeight(weight: Double?): Boolean =
    !(weight == null || weight < 0 || weight > 300)

fun validateHeight(height: Double?): Boolean =
    !(height == null || height < 0 || height > 3)


fun classifyIMC (imc: Double) : String{
    return when {
        imc < 18.5 -> "Abaixo do peso"
        imc in 18.5..24.9 -> "Peso normal"
        imc in 25.0..29.9 -> "Sobrepeso"
        imc in 30.0..34.9 -> "Obesidade grau I"
        imc in 35.0..39.9 -> "Obesidade grau II"
        imc > 39.9 -> "Obesidade grau III"
        else -> "Desconhecido"
    }
}


enum class ClassifyIMC(val description: String) {
    DESCONHECIDO("Desconhecido"),
    ABAIXO_DO_PESO("Abaixo do peso"),
    PESO_NORMAL("Peso normal"),
    SOBREPESO("Sobrepeso"),
    OBESIDADE_GRAU_I( "Obesidade grau I"),
    OBESIDADE_GRAU_II("Obesidade grau II"),
    OBESIDADE_GRAU_III( "Obesidade grau III");

    companion object {
        fun generateClassIMC(imc: Double): ClassifyIMC {
            return when {
                imc < 18.5 -> ClassifyIMC.DESCONHECIDO
                imc in 18.5..24.9 -> ClassifyIMC.PESO_NORMAL
                imc in 25.0..29.9 -> ClassifyIMC.SOBREPESO
                imc in 30.0..34.9 -> ClassifyIMC.OBESIDADE_GRAU_I
                imc in 35.0..39.9 -> ClassifyIMC.OBESIDADE_GRAU_II
                else -> ClassifyIMC.OBESIDADE_GRAU_III
            }
        }
    }
}

fun main(){

    println("Bem vindo. Insira o peso e a altura.")
    println("Peso: ")
    val weight = readlnOrNull()?.toDoubleOrNull()

    println("Altura: ")
    val height = readlnOrNull()?.toDoubleOrNull()


    if(!validateWeight(weight = weight)){
        println("Valor de peso invalido.")
        return
    }

    if(!validateHeight(height = height)){
        println("Valor de peso invalido.")
        return
    }


    val imc = calcularIMC(weight = weight!!, height = height!!)

    val classify = generateClassIMC(imc = imc)

    println("O seu IMC é ${"%.1f".format(imc)} e a sua classificação é: '${classify.description}'.")

}
