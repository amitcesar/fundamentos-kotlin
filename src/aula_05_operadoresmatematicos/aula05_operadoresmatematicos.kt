package aula_05_operadoresmatematicos

import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.pow
import kotlin.math.roundToInt

fun main(){
    val num1 = 4
    val num2 = 2

    println("BASICOS")

    println(num1+num2)
    println(num1-num2)
    println(num1*num2)
    println(num1/num2)
    println(num1%num2)

    println("INCREMENTO")
    var num3 = 10
    var num4 = 20

    num3++
    num4--
    println(num3)
    println(num4)

    println("atribuição composta").toString().uppercase()

    var num5 = 1
    println("+=")
    num5 += num1 // num5 = 1 + 4 = 5
    println(num5)

    println("-=")
    num5 -= num1 // num5 = 5 - 4 = 1
    println(num5)

    println("*=")
    num5 *= num1 // num5 = 1 * 4 = 4
    println(num5)

    println("/=")
    num5 /= num1 // num5 = 4 / 4 = 1
    println(num5)

    println("%=")
    num5 %= num1 // num5 = 1 % 4 = 1
    println(num5)

    println("Lib Math")

    val value = 2.9
    val valueRounded = value.roundToInt()
    println(valueRounded)

    val valueFloor = Math.floor(value)
//    val valueFloor = floor(value)
    println(valueFloor)

    val valueCeil = Math.ceil(value)
//    val valueCeil = ceil(value)
    println(valueCeil)

    //LOG, SIM AQUELE LOG

    val base = 2.0
    val expoente = 3.0

    val valuePow = Math.pow(base, expoente)
//    val valuePow = base.pow(expoente)
    println(valuePow)

}