package aula_23_classes_aninhadas

class Car(val model: String, val year: Int) {
    class Engine {
        class Fuel (val TypeName: String) {

            fun fuelCar() {
                println("Abastecendo o carro com $TypeName")

            }
        }

        fun start(){
            println("Ligando....")
        }
    }
}

fun main(){
    val HB20 = Car(model = "HB20" , year = 2020)
    val carEngine = Car.Engine()
    val fuelType = Car.Engine.Fuel("Aditiva")
}