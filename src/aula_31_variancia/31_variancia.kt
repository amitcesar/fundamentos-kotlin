package aula_31_variancia

open class Animal(val name: String)

class Dog: Animal(name = "Cachorro")
class Cat: Animal(name = "Gato")
class Bird: Animal(name = "Passaro")

class Feeder<in T : Animal>{
    fun feed(animal: T) {
        println("${animal.name} foi alimentado.")
    }
}

open class Drink(val name: String)

class Juice: Drink(name = "Suco")
class Soda: Drink(name = "Refrigerante")
class Beer: Drink(name = "Cerveja")

class Cup<out T : Drink>(val drink: T, val amount: Int)

fun serveDrink(cup: Cup<Drink>){
    println("Servindo a bebida ${cup.drink.name} de ${cup.amount} ml")
}

fun main(){
    val catFeeder = Feeder<Cat>()
    val dogFeeder = Feeder<Dog>()
    catFeeder.feed(animal = Cat())

    dogFeeder.feed(animal = Dog())

    serveDrink(cup = Cup<Juice>(drink = Juice(), amount = 300))
    serveDrink(cup = Cup<Beer>(drink = Beer(), amount = 500))
}