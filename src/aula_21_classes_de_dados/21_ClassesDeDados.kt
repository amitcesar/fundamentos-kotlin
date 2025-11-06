package aula_21_classes_de_dados

class UserClass(val name: String, val age: Int)

data class UserDataClass(val name: String, val age: Int)

fun main(){
    val userClass = UserClass(name = "Erick", age = 33)
    val userDataClass = UserDataClass("Maria" , age= 33)

    println(userClass.toString())
    println(userDataClass.toString())

    val jose = UserDataClass("Jose" , age = 30)
    val jose2 = UserDataClass("Jose" , age = 30)
    val maria = UserDataClass("Maria" , age = 33)

    val doe = UserDataClass("JOE DOE" , age = 77)
    val userClass2 = userClass

    println(jose == jose2)
    println(userClass == userClass2)

    val copyMaria = maria.copy()
    println(copyMaria)


    val (nome, idade) = doe
    println(nome)
    println(idade)

}