package aula_17_classes

import kotlin.random.Random
import kotlin.random.nextInt


class Person(val name: String = "Joe Doe",val lastName: String, val age: Int = 14) {

    val fullName: String = "$name $lastName"
    private val password: String = name + Random.nextInt(999)

    private fun usePassword(){
        println("PASSWORD: $password")
    }

    fun work(){
        usePassword()
        println("$name, $age Workando...")
    }

}

fun main(){
    val pedro: Person = Person(name = "Pedro", age = 20, lastName = "China")
    val maria: Person = Person(name = "Mariae", lastName = "das Gracas" )
    val joeDoe: Person = Person(lastName = "Doe22")

    pedro.work()
    maria.work()
    joeDoe.work()

    println(pedro.fullName)
    println(maria.fullName)
}
