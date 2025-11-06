package aula_04_operadores_logicos

fun main(){

    val a = true
    val b = false
    val c = true

    val result = a && b
    val result2 = a && c

    println("OPERACAO COM E(&&)")
    println(result)
    println(result2)


    val result3 = a || b
    val result4 = a || c

    println("OPERACAO COM OU (||)")
    println(result3)
    println(result4)

    val e = true
    val f = !e

    println("OPERACAO COM NEGACAO (!)")
    println(f)

    println("OPERACAO DE IGUALDADE (==) E DIFERENTE DE (!=)")
    val num1  = 10
    val num2 = 5

    println(num1 == num2)
    println(num1 != num2)




    println("OPERADORES PERTENCE E NAO PERTENCE (is e !is)")

    val num: Any = 1
    val numText: Any = "1"

    println("OPERADOR DO TIPO")
    println(num is String)
    println(numText is String)

    println("OPERADOR SE NAO PERTENCE AO TIPO")
    println(num !is String)
    println(numText !is String)


    println("OPERADOR SE PERTENCE in  ")
    val range = 1 .. 10
    val x = 5
    val y = 15

    println(x in range)
    println(y in range)

    println("OPERADOR SE NAO PERTENCE (!in) ")
    println(x !in range)
    println(y !in range)
}