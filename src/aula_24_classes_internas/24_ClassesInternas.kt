package aula_24_classes_internas

class Car(val model: String, val year: Int){
   inner class Engine {


        fun start(){
            println("Ligando o motor de modelo $model e ano $year.. VRUM VRUM")
        }
       fun stop(){
           println("Parando o motor de modelo $model e ano $year")
       }

       inner class Fuel(val typeFuelName: String) {
           fun fuelCar(){
               stop()
               println("Abastecendo o carro $model, $year com $typeFuelName.")
               start()
           }
       }

    }
}

fun main(){
    val carEngine = Car(model = "Chevrolet Onix", year = 2021).Engine()
    val carEngine2 = Car(model = "GOLF GTI", year = 2022).Engine()

    val carEngineFuelType = carEngine.Fuel("Aditivo")
//    carEngine.start()
//    carEngine2.start()

    carEngineFuelType.fuelCar()
}