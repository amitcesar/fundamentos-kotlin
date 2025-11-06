package aula_12_Funcoes


fun isEven(num: Int): Boolean {
//    println("$num eh par? ${num % 2 == 0}")
   return num % 2 == 0
}

fun main(){
    val num = 4

    isEven(num = num)
    println("$num eh par? ${isEven(num=num)}")
}