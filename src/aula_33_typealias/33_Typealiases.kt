package aula_33_typealias

typealias Operation = (Int, Int) -> Int

fun mathOperation(a: Int, b: Int, operation: Operation): Int {
    return operation(a, b)
}

val soma: Operation = {a,b -> a+b}

typealias NomeDoAluno = String
typealias NotasDoAluno = List<Int>

typealias MapaDeEstudantes = Map<NomeDoAluno, NotasDoAluno>

fun processarNotas(mapaDeEstudantes: MapaDeEstudantes) {

    for ((nome,notas) in mapaDeEstudantes){
        println("Estudante: $nome | notas: ${notas.joinToString()}")
    }

}

fun main(){

    val estudantes: MapaDeEstudantes = mapOf(
        "Alyce" to listOf(5,6,8),
        "Ricardo" to listOf(4,7,9)
    )

    val resultado2 = mathOperation(10, 5) { a, b -> a * b }
    val resultado3 = mathOperation(10, 5) { a, b -> a - b }

    processarNotas(estudantes)
}