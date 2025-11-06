package aula_11_lacos_de_repeticao

fun main(){
    val list = listOf(1,2,3,5,10)
    val list2 = listOf(1,2,3,5,10,22,33,44,55,66,77)
    for (item in list){
        println(item)
    }

    list.forEach { item ->
        println(item)
    }

    list.forEachIndexed { index, item ->
        println("index = $index | item = $item")
    }

    for((index, item) in list.withIndex()){
        if (index == 0){
            continue
        }


        println("indexFOR = $index | item = $item" )
    }

    var index = 1
    val maxLimit = 5

    while (index <= maxLimit) {
        println("$index ... WHILE")
        index++
    }

    var index2 = 1
    do {
        println(index)
        if (index2 == 3)
            break
        index2++
    } while (index2 <= 5)


    loop@ for (i in 1 .. 3){
        for (j in 1..3){
            if (i == 2 && j ==2 ){
                break@loop
            }
            println("LACOS i=$i e j=$j")
        }
    }
    var index3 = 5
    repeat(5){
        println(index3)
        index3++
    }
}