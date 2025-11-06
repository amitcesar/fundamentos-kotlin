package aula_35_bloco_init

data class Pessoa(val name: String, val age: Int) {
    init {
        require(name.isNotEmpty()){"Nome nao pode ser vazio"}
        println("Pessoa criada: $name, $age anos")
    }
}

data class Carro(val model: String, val mark: String) {
    var year: Int = 0

    init {
        println("Inicializando carro $mark, $model")
    }

    constructor(mark: String, model: String, year: Int) : this(mark,model) {
        this.year = year
        println("Ano do carro: $year")
        println("Bateu")
    }
}

fun main(){
//    val alyce = Pessoa("Alyce", age = 26)
//    println(alyce)

    val uno = Carro(mark = "Fiat", model = "Uno" , year = 2019)
    val uno2 = Carro(mark = "Fiat3", model = "Uno" , year = 2021)
    val uno3 = Carro(mark = "Fiat4", model = "Uno" , year = 2024)
    val uno4 = Carro(mark = "Fiat5", model = "Uno" , year = 2025)
}