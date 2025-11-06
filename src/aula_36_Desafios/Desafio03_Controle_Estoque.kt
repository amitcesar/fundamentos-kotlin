package aula_36_Desafios

data class Product( val id: Int,
                     var name: String,
                     var price: Double,
                     var storage: Int) {}



fun main(){

    val products = mutableListOf<Product>()

    while (true) {
        println("\n=== CONTROLE DE ESTOQUE ===")
        println("1 - Inserir Produto")
        println("2 - Atualizar Produto")
        println("3 - Deletar Produto")
        println("4 - Buscar Produto por ID")
        println("5 - Sair")
        print("Escolha uma opção: ")

        when(readLine()?.toIntOrNull()) {
            1 ->   insertProduct(products)
            2 ->  updateProduct(products)
            3 ->  deleteProductById(products)
            4 ->  findProductById(products)
            5 -> {
                println("Saindo...")
                return
            }

            else -> println("Opção inválida!")
        }

        showStock(products)
    }
}

fun showStock(products : MutableList<Product>) {
    println("\n--- ESTOQUE ATUAL ---")
    if(products.isEmpty()){
        println("\n--- VAZIO ---")

    } else {
        println("Total de produtos: ${products.size}")

        products.forEach {
            println("ID: ${it.id} | ${it.name} | R$ ${it.price} | Estoque: ${it.storage}")
        }

    }
}

fun insertProduct(products: MutableList<Product>) {
    println("\n--- INSERIR PRODUTO ---")

    print("ID: ")
    val id = readln().toInt()

    print("Nome: ")
    val name = readln()

    print("Preço: ")
    val price = readln().toDouble()

    print("Quantidade em estoque: ")
    val storage = readln().toInt()

    if (products.any { it.id == id }) {
        println("Já existe um produto com este ID!")
        return
    }

    products.add(Product(id, name, price, storage))
    println("Produto adicionado com sucesso!")

}

fun updateProduct(products: MutableList<Product>){
    print("Digite o id do produto a ser alterado: ")
    val id = readln().toInt()
    val product = products.find { it.id == id }

    if (product == null){
        println("Produto com ID $id não encontrado!")
        return
    }

    println("\nProduto encontrado: $product")


    println("\nO que deseja atualizar?")
    println("1 - Nome")
    println("2  - Preço")
    println("3 - Quantidade em estoque")

    print("Escolha: ")

    when(readln().toIntOrNull()){
        1 -> {
            println("Altere o nome: ")
            val newName = readln()
            product.name = newName
        }
        2 -> {
            println("Novo preço: ")
            val newPrice = readln().toDouble()
            product.price = newPrice
        }
        3 -> {
            print("Nova quantidade: ")
            val newStorage = readln().toIntOrNull()
            if (newStorage != null) product.storage = newStorage
        }
        else -> println("Opção inválida!")
    }


}

fun deleteProductById(products: MutableList<Product>){
    print("Digite o ID para ser excluído: ")
    val id = readln().toInt()
    val productRemoved = products.removeIf { it.id == id }

    if (productRemoved){
        println("PRODUTO EXCLUIDO COM SUCESSO:")
    } else {
        println("Produto com ID $id não encontrado!")
    }


}

fun findProductById(products: MutableList<Product>){

    print("\"Digite o ID para ser excluído: \" ")
    val id = readln().toInt()
    val product = products.find { it.id == id }

    if (product == null){
        println("Produto com ID $id não encontrado!")
        return
    }

    println("\nProduto encontrado: ID: ${product.id} | ${product.name} | R$ ${product.price} | Estoque: ${product.storage} ")


    return
}