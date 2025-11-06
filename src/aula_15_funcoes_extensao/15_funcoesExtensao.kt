package aula_15_funcoes_extensao


fun String.isPalindrome() : Boolean {
    return this == this.reversed()
}

fun Double.format(decimalDigits: Int): String {
    return "%.${decimalDigits}f".format(this)
}

fun main(){
    println("Amanda".isPalindrome())
    println("radar".isPalindrome())

    println(3.14159.format(3))
}