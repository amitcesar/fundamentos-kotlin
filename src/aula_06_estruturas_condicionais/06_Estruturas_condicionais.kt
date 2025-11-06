package aula_06_estruturas_condicionais

fun main(){
    var x = 100
    var y = 150

    val result = if (x > y){
        "x > y"
    } else if (x < y){
        "x < y"
    } else if (x == y){
        "x == y"
    } else {
        "else"
    }


    println("if/ else if/ else:")
    println(result)

    val result2 = when(x) {
        in 1..99 -> "1..100"
        100 -> "100"
        in 101..200 -> "101..200"
        else -> "else"
    }

    println("when x:")
    println(result2)

    val result3 = when(y) {
        in 1..100 -> "1..100"
        100 -> "100"
        in 101..200 -> "101..200"
        else -> "else"
    }

    println("when y:")
    println(result3)
}