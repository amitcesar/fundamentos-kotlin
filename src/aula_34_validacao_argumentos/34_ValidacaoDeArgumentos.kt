package aula_34_validacao_argumentos

fun divide(a: Int, b:Int): Int {
    require(b!=0) {"O divisor nao pode ser zero."}
    return a/b
}

fun printName(name: String) {
    val nameNotNull = requireNotNull(name) {"o nome de usuario nao foi definido no momento. "}

    println("Nome: $nameNotNull")
}

fun processingNoteList(list: List<Int>) {
    check(list.isNotEmpty()) {
        " a lista nao pode ser processada. Nenhum item encontrado"
    }

    println("Processando lista de tamanho ${list.size}")


    check(list.any{it != 0}) {
        "Aluno reprovado. Nota 0 encontrada"
    }
    println("a media eh : ${list.sum() / list.size}")
}

fun main(){
   val  notes1 = listOf(1,3,4,5,6)
   val notes2 = listOf(1,4,3,0)
    processingNoteList(notes1)
    processingNoteList(notes2)
}