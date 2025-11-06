package aula_32_fun_inline_reified


inline fun executeAction(action: () -> Unit ) {
    println("iniciando a acao....")

    action()
    println("Finalizando a acao....")
}

inline fun <reified T>printTypeName(){
    println(T::class.simpleName)
}

open class Drink(val name: String)

class Juice: Drink(name = "Suco")
class Soda: Drink(name = "Refrigerante")
class Beer: Drink(name = "Cerveja")

class Cup<out T : Drink>(val drink: T, val amount: Int)

inline fun <reified T: Drink> serveDrink(cup: Cup<T>){
    println("[${T::class.simpleName}] Servindo a bebida ${cup.drink.name} de quantidade ${cup.amount} ml.")
}


fun main(){

    printTypeName<String>()
    printTypeName<Int>()
    printTypeName<Boolean>()


    val juice = Juice()
    val juiceCup = Cup(drink = juice, amount = 500)

    serveDrink(cup = juiceCup)
}