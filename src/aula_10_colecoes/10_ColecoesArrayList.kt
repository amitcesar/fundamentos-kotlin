package aula_10_colecoes

fun main(){

    println("Arrays")
    val array1: Array<Int> = arrayOf(1,2,3,4,5)
    val array2: Array<String> = arrayOf("1", "2", "3", "4")

    val array3: Array<Int> = arrayOf(6,7,8,9)
    val sumArray = array1+ array3

    println(array1.joinToString())
    println(array2.joinToString())
    println(sumArray.joinToString())

    //list
    println("Lists")



    val list = listOf(-1,1,2,3,4,5,"Sete", false, 3, 4.0, 10, 20)
    val mutableList = mutableListOf(1,2,3)

    mutableList.add(4)
    println(mutableList)

    val listInt : List<Int> = list.filterIsInstance<Int>()
    println(listInt)

    val listHigherThan2 = list.filter { it is Int && it > 2  }
    println(listHigherThan2)

    val listIntMessy = listOf(9,18,70,-1, -110, 3 , 750, 8, 16, 32_550, 2)
    val listStringMessy = listOf("Bernado", "Amanda", "Jhonathan",  "Roberto", "Clara")

    println(listIntMessy.sorted())
    println(listStringMessy.sorted())

    println(listIntMessy.reversed())
    println(listStringMessy.reversed())

    val intMax = listIntMessy.max()
    val intMin = listIntMessy.min()

    println(intMax)
    println(intMin)

    val findFirstOdd = list.find { it is Int && it % 2 != 0 }
    val findLastOdd = list.findLast { it is Int && it % 2 != 0 }

    println(findFirstOdd)
    println(findLastOdd)

    val booleanMapIntHigherThan10 = listIntMessy.map { it > 10 }

    println(booleanMapIntHigherThan10)

    // outros metodos importantes
    println(list.first())
    println(list.last())
    println(list.subList(0, 3))
    println(list[3])
    println(list.indexOf(4))
    println(list.indices)
    println(list.size)
    println(list.isEmpty())
    println(list.isNotEmpty())
    println(list.drop(2))
    println(list.dropLast(2))
    println(list.dropWhile { it is Int })
    println(listInt.any { it < 0 })
    print(listStringMessy.any { it.startsWith("Z") })
    println(list.all { it is Int })
    println(list.zip(listInt))
    println(list.elementAt(1))
    println(list.getOrNull(10))
    println(listInt.mapIndexed { index, item -> index + item })
}