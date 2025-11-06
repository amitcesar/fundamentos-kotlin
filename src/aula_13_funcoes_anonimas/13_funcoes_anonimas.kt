package aula_13_funcoes_anonimas

fun main(){
    val sum = 2 + 2
    val funSum = {a: Int, b: Int -> a + b}

    println(funSum(3,3))
    
}