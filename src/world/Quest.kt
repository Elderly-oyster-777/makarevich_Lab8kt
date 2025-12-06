package world

open class Mission(val title: String, val reward: Int) {
    open fun describe() {
        println("Миссия: $title, награда: $reward")
    }
}

class Quest(
    title: String,
    val duration: Int,
    reward: Int,
    val difficulty: String,
    val questType: QuestType
) : Mission(title, reward) {

    override fun describe() {
        println("Квест '$title' на $duration часов, сложность: $difficulty, награда: $reward золотых")
        println("Тип квеста: ${questType.description}")
    }

    fun printInfo() {
        println("Название квеста: $title")
        println("Тип квеста: ${questType.description}")
        println("Время выполнения: $duration ч.")
        println("Награда: $reward золотых")
        println("Уровень сложности: $difficulty")
    }

    // Для сохранения в файл
    fun toCsvString(): String {
        return "$title,$duration,$reward,$difficulty,${questType.name}"
    }

    companion object {
        fun fromCsvString(csv: String): Quest? {
            val parts = csv.split(",")
            if (parts.size != 5) return null

            return try {
                Quest(
                    title = parts[0],
                    duration = parts[1].toInt(),
                    reward = parts[2].toInt(),
                    difficulty = parts[3],
                    questType = QuestType.valueOf(parts[4])
                )
            } catch (e: Exception) {
                null
            }
        }
    }
}