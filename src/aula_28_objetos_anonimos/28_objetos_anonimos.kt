package aula_28_objetos_anonimos

interface ClickCallback {
    fun onClick()
}



fun main(){
    val x = 11

    val objectTemp = object {
        val property1 : Int = 7
        val propert2 : String = "Kotlin"

        fun method1(){
            println(x)
        }
    }

    objectTemp.method1()

    val buttonClickCallback = object : ClickCallback {
        override fun onClick() {
            println("Cliquei!")
        }

    }

    buttonClickCallback.onClick()
}