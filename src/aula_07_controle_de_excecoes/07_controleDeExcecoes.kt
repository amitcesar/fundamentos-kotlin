package aula_07_controle_de_excecoes

fun main(){
    var x = 1

    try {

        x = 1/0
    } catch (e: ArithmeticException) {
        println("Error de expressao aritmetica. " )
    } catch (e: Exception) {
        x = 3
        println("Error" )
    } finally {
        x = 4
        println("finally")
    }
    println(x)
}