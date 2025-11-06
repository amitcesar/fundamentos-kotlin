package aula_29_classes_seladas

sealed interface Animal {
    data class Dog(val bread: String) : Animal {
        override fun sound(): String {
            return "Au!"
        }
    }

    data class Cat(val color: String) : Animal {
        override fun sound(): String {
            return "Miau!"
        }
    }

    data object Bird : Animal {
        override fun sound(): String {
            return "Piu!"
        }
    }

    data object Cow: Animal {
        override fun sound(): String {
            return "Muu!"
        }
    }

    fun sound(): String
}

sealed class Result {
    data class Success(val data: String): Result()
    data class Error(val exception: Exception): Result()
    data object Loading : Result()
}

fun handleResult(result: Result){
    println(
        when(result){
            is Result.Error -> "Um Erro aconteceu, ${result.exception.message}"
            Result.Loading -> "Carregando..."
            is Result.Success -> "Sucesso! ${result.data}"
        }
    )
}



object Database {
    fun getContacts() : Result {
        return Result.Success(data = listOf("Cesar, Lucca, Atlas").joinToString())
    }
    fun insertContacts(contact: String) : Result {
        return Result.Error(exception = IllegalArgumentException("Algum erro aconteceu"))
    }
    fun updateContact(id: Int, newContact: String): Result{
        return Result.Loading
    }
}

fun handleAnimal(animal: Animal) {
    println(
        when(animal) {
            is Animal.Cat -> "O animal é um gato. O som que ele faz é ${animal.sound()} e sua cor é ${animal.color}."
            is Animal.Dog -> "O animal é um cachorro. O som que ele faz é ${animal.sound()} e a sua raça é ${animal.bread}."
            Animal.Bird -> "O animal é um pássaro. O som que ele faz é ${animal.sound()}."
            Animal.Cow -> "O animal é uma vaca. O som que ele faz é ${animal.sound()}."
        }
    )
}
fun main(){
    val contacts : Result = Database.getContacts()
    val isContactInserted : Result = Database.insertContacts(contact = "Jackie")
    val contactUpdated : Result = Database.updateContact(id = 2, newContact = "Mariluh")

    handleResult(contacts)
    handleResult(isContactInserted)
    handleResult(contactUpdated)

    val dog = Animal.Dog(bread = "SRD")
    val bird = Animal.Bird
    val cow = Animal.Cow

    handleAnimal(dog)
    handleAnimal(bird)
    handleAnimal(cow)
}