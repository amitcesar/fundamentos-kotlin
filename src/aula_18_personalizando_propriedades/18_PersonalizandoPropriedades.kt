package aula_18_personalizando_propriedades

class Person(
    val name: String
) {
    var age: Int = 0
        set(value) {
            if (value >= 0) field = value
            else println("Idade nao pode ser negativa")
        }
    var height : Double = 0.0
        get() = Math.ceil(field)

}

fun main(){
    val joaum = Person(name = "Joaum")

    joaum.age = 30
    joaum.height = 175.9

    println(joaum.age)
    println(joaum.height)

    joaum.age = -1


}