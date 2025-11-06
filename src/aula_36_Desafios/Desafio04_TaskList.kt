package aula_36_Desafios


import java.time.LocalDateTime


data class Task (
    val id:Int,
    val title: String,
    val description: String?,
    var isCompleted: Boolean,
    val createdAt: LocalDateTime
) {
    companion object {
        private var lastId = 0

        fun generateId(): Int {
            lastId++
            return lastId
        }
    }
}

sealed class TaskResult {
    data class Success(val message: String): TaskResult()
    data class Error(val message: String): TaskResult()
}

fun Task.toFormattedString(): String {
    return """
        |ID: $id
        |Título: $title
        |Descrição: ${description ?: "Nenhuma"}
        |Status: ${if (isCompleted) "Concluída" else "Pendente"}
        |Criada em: $createdAt
        |-----------------------------------
    """.trimMargin()
}

fun List<Task>.completedCount(): Int {
    return this.count { it.isCompleted }
}

class TaskManager {
    private val tasks = mutableListOf<Task>()

    fun createTask(): TaskResult {

        try {
            print("Título da tarefa: ")
            val title = readln()

            print("Descrição (opcional): ")
            val description = readln()

            println("Foi finalizada? (true/false): ")
            val isCompleted = readln().toBoolean()

            require(title.isNotEmpty()) { "o titulo nao pode ser vazio." }

            val task = Task(
                id = Task.generateId(),
                title = title,
                description = description,
                isCompleted = false,
                createdAt = LocalDateTime.now()
            )

            tasks.add(task)
//            println("Tarefa '${task.title}' adicionada com ID: ${task.id}")

            return TaskResult.Success("Tarefa '${task.title}' adicionada com ID: ${task.id}")

        } catch (e: IllegalArgumentException){
            return TaskResult.Error(e.message ?: "Erro ao criar tarefa")
        }

    }

    private fun findTaskOrThrowError(id: Int): Task {
        return tasks.find { it.id == id }
            ?: throw IllegalArgumentException("Tarefa com ID $id não encontrada")
    }


    fun showAllTasks() {
        println("\n--- TODAS AS TAREFAS (${tasks.completedCount()}/${tasks.size} concluídas) ---")

        if(tasks.isEmpty()){
            println("Nenhuma tarefa encontrada")
        } else {
//            tasks.forEach { task ->
//                val (_, title, _, isCompleted, _) = task
//                val status = if (isCompleted) "✓" else "✗"
//                println("$status $title")
//
//            }
            tasks.forEach { task ->
                println(task.toFormattedString())
            }
        }
    }



    fun findTaskById(): TaskResult {

        return try {
            print("Digite o ID da tarefa: ")
            val id = readln().toIntOrNull() ?: throw IllegalArgumentException("ID inválido")
            val task = findTaskOrThrowError(id)
            TaskResult.Success("Tarefa encontrada: ${task.toFormattedString()}")

        } catch (e: IllegalArgumentException) {
            TaskResult.Error(e.message ?: "Erro ao buscar tarefa")
        }

    }

    fun updateTaskStatus(): TaskResult {
       return try {
           print("Digite o ID da tarefa para alterar status: ")
           val id = readln().toIntOrNull()?: throw IllegalArgumentException("ID inválido")

           val task = findTaskOrThrowError(id)
                task.isCompleted = !task.isCompleted

           val status = if (task.isCompleted) "concluída" else "pendente"
           TaskResult.Success("Tarefa '${task.title}' marcada como $status")

       } catch (e: IllegalArgumentException) {
           TaskResult.Error(e.message ?: "Erro ao buscar tarefa")
       }

    }

    fun deleteTaskById(): TaskResult{
    return try {
        print("Digite o ID da tarefa para excluir: ")
        val idToRemove = readln().toIntOrNull()?: throw IllegalArgumentException("ID inválido")

        val task = findTaskOrThrowError(idToRemove)
        tasks.remove(task)

        TaskResult.Success("Tarefa '${task.title}' removida com sucesso!")

    } catch (e: IllegalArgumentException) {
        TaskResult.Error(e.message ?: "Erro ao excluir tarefa")
    }

    }

    fun filterTasks(){
        println("\nFiltrar tarefas:")
        println("1 - Concluídas (${tasks.completedCount()})")
        println("2 - Pendentes (${tasks.size - tasks.completedCount()})")
        print("Escolha: ")

        when(readln().toIntOrNull()){
            1->  {
                val completedTasks = tasks.filter { it.isCompleted }
                println("\n--- TAREFAS CONCLUÍDAS (${completedTasks.size}) ---")
                completedTasks.forEach { task ->
                   println(task.toFormattedString())
                }
            }
            2 -> {
                val unfinishedTasks = tasks.filter { !it.isCompleted }
                println("\n--- TAREFAS PENDENTES (${unfinishedTasks.size}) ---")
                unfinishedTasks.forEach {
                        task ->
                    println(task.toFormattedString())
                }
            }
            else -> println("Opção inválida!")
        }
    }

}

fun main(){
    val taskManager = TaskManager()


    while (true) {
        println("\n=== GERENCIADOR DE TAREFAS ===")
        println("1 - Adicionar tarefa")
        println("2 - Listar todas as tarefas")
        println("3 - Buscar tarefa por ID")
        println("4 - Atualizar status da tarefa")
        println("5 - Excluir tarefa")
        println("6 - Filtrar tarefas")
        println("7 - Sair")
        print("Escolha uma opção: ")

        when(readln().toIntOrNull()){
            1-> {
                val result = taskManager.createTask()
                handleResult(result)
            }
            2-> {taskManager.showAllTasks()}
            3-> {
                val result = taskManager.findTaskById()
                handleResult(result)
            }
            4-> {
                val result = taskManager.updateTaskStatus()
                handleResult(result)
            }
            5-> {
                val result = taskManager.deleteTaskById()
                handleResult(result)
            }
            6-> {taskManager.filterTasks()}
            7-> {
                println("Saindo...")
                return
            }
        }
    }
}

fun handleResult(result: TaskResult) {
    when(result){
        is TaskResult.Success -> println("✅ ${result.message}")
        is TaskResult.Error -> println("❌ ${result.message}")
    }
}