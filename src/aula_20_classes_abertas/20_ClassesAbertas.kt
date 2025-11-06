package aula_20_classes_abertas

open class Animal(val name: String, ) {

    open val age: Int = 10
    open fun sound(){
        println("$name: som")
    }
}

class Dog(override val age: Int) : Animal(name = "Caramelo") {
    override fun sound() {
        println("$name: AU!")
    }
}

fun main(){
    val dog = Dog(age = 12)
    dog.sound()
    println(dog.age)
}