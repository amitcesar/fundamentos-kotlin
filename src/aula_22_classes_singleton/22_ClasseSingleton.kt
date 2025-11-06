package aula_22_classes_singleton

object Database {
    val url: String = "jdbc://mysql://localhost:8080/mydb"
    private val user: String = "admin"
    private val password: String  = "coxinha123"

    fun connect(){
        println("Conecntando o DB $url | $user | password: $password")
    }
}

fun main(){
    Database.connect()

}