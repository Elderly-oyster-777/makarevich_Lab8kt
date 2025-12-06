import java.io.File

class ToDoManager(private val fileName: String = "todo.txt") {
    private val file = File(fileName)

    fun start() {
        while (true) {
            println("\n=== МЕНЮ ЗАДАЧ ===")
            println("1 - Добавить задачу")
            println("2 - Показать все задачи")
            println("3 - Удалить задачу")
            println("4 - Очистить все задачи")
            println("5 - Сохранить задачи")
            println("0 - Выход")
            print("Выберите действие: ")

            when (readln()) {
                "1" -> addTask()
                "2" -> showTasks()
                "3" -> removeTask()
                "4" -> clearAllTasks()
                "5" -> saveTasks()
                "0" -> {
                    println("Выход из программы.")
                    break
                }
                else -> println("Некорректный ввод. Попробуйте снова.")
            }
        }
    }

    private fun addTask() {
        print("Введите новую задачу: ")
        val task = readln()
        if (task.isNotBlank()) {
            file.appendText("$task\n")
            println("Задача добавлена.")
        } else {
            println("Задача не может быть пустой.")
        }
    }

    private fun showTasks() {
        val tasks = loadTasks()
        if (tasks.isEmpty()) {
            println("Список задач пуст.")
        } else {
            println("Все задачи:")
            tasks.forEachIndexed { index, task ->
                println("${index + 1}. $task")
            }
        }
    }

    private fun removeTask() {
        val tasks = loadTasks().toMutableList()
        if (tasks.isEmpty()) {
            println("Список задач пуст.")
            return
        }

        showTasks()
        print("Введите номер задачи для удаления: ")
        val num = readln().toIntOrNull()

        if (num == null || num !in 1..tasks.size) {
            println("Некорректный номер.")
        } else {
            val removed = tasks.removeAt(num - 1)
            saveAllTasks(tasks)
            println("Задача \"$removed\" удалена.")
        }
    }

    private fun clearAllTasks() {
        if (file.exists()) {
            file.writeText("")
            println("Все задачи удалены.")
        } else {
            println("Файл с задачами не найден.")
        }
    }

    private fun saveTasks() {
        val tasks = loadTasks()
        if (tasks.isEmpty()) {
            println("Нет задач для сохранения.")
        } else {
            saveAllTasks(tasks)
            println("Задачи сохранены в файл: $fileName")
        }
    }

    private fun loadTasks(): List<String> {
        return if (file.exists()) {
            file.readLines().filter { it.isNotBlank() }
        } else {
            emptyList()
        }
    }

    private fun saveAllTasks(tasks: List<String>) {
        file.writeText("")
        tasks.forEach { task ->
            file.appendText("$task\n")
        }
    }
}

// Функция main для запуска To-Do менеджера
fun mainToDo() {
    println("=== To-Do МЕНЕДЖЕР ===")
    val manager = ToDoManager()
    manager.start()
}