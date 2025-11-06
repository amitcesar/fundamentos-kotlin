package aula_33_destructuring

data class Person(val name: String, val lastName: String, val age: Int)

class Animal (val name:String, val age: Int) {
    operator fun component1() = name
    operator fun component2() = age
}

fun main() {
    val (name, lastName, age) = Person(name = "Maria", lastName = "Silva" , age = 33)

    val (a,b) = Pair<String, String>("a", "b")
}