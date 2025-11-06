package aula_25_classes_abstratas

abstract class Vehicle(val color: String) {
    abstract val maxSpeed: Int
    abstract val wheelAmount: Int
    abstract fun startMovement()

    fun info() {
        println("""
            Velocidade Máxima = $maxSpeed Km/h
            Quantidade de rodas = $wheelAmount
            """.trimIndent())
    }

}

class Car(val model: String, val year: Int, color: String, ): Vehicle(color = color){
    override val maxSpeed: Int
        get() = 180
    override val wheelAmount: Int
        get() = 4

    override fun startMovement() {
        println("Ligando motor....")
    }

    override fun toString(): String {
        super.info()
        return "$model , $year"
    }

}

class Bike(color: String): Vehicle(color = color){
    override val maxSpeed: Int
        get() = 80
    override val wheelAmount: Int
        get() = 2

    override fun startMovement() {
        println("Pedalando....")
    }

}

fun main(){
    val car = Car(
        color = "Branco",
        model = "Chevrolet Onix",
        year = 2024
    )

    val calloy = Bike(
        color = "Azul"
    )

    println(car)
    println(calloy.maxSpeed)
    println(calloy.wheelAmount)

    calloy.info()
}