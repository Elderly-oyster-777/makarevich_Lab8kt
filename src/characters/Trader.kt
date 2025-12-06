package characters

import world.Quest
import world.QuestType
import java.io.File

class Trader(
    val name: String,
    private val questFileName: String = "trader_quests.txt"
) {
    private val quests = mutableListOf<Quest>()
    private val file = File(questFileName)

    init {
        loadQuestsFromFile()
    }

    fun showAvailableQuests() {
        println("Доступные квесты от $name:")
        if (quests.isEmpty()) {
            println("  (нет доступных квестов)")
        } else {
            quests.forEachIndexed { index, quest ->
                println("  ${index + 1}. ${quest.title} (${quest.questType.description}) - Награда: ${quest.reward} золота")
            }
        }
    }

    fun giveQuest(index: Int): Quest? {
        return if (index - 1 in quests.indices) {
            quests.removeAt(index - 1).also { removedQuest ->
                println("Торговец $name выдал квест: ${removedQuest.title}")
                saveQuestsToFile()
            }
        } else {
            null
        }
    }

    fun addQuest(quest: Quest) {
        quests.add(quest)
        println("Квест '${quest.title}' добавлен в список $name.")
        saveQuestsToFile()
    }

    fun removeQuest(index: Int): Boolean {
        return if (index - 1 in quests.indices) {
            val removed = quests.removeAt(index - 1)
            println("Квест '${removed.title}' удалён из списка $name.")
            saveQuestsToFile()
            true
        } else {
            false
        }
    }

    private fun saveQuestsToFile() {
        try {
            file.writeText("")
            quests.forEach { quest ->
                file.appendText("${quest.toCsvString()}\n")
            }
            println("Квесты сохранены в файл: $questFileName")
        } catch (e: Exception) {
            println("Ошибка при сохранении квестов: ${e.message}")
        }
    }

    private fun loadQuestsFromFile() {
        if (file.exists()) {
            try {
                val lines = file.readLines()
                quests.clear()
                lines.forEach { line ->
                    Quest.Companion.fromCsvString(line)?.let { quest ->
                        quests.add(quest)
                    }
                }
                println("Загружено ${quests.size} квестов из файла: $questFileName")
            } catch (e: Exception) {
                println("Ошибка при загрузке квестов: ${e.message}")
            }
        } else {
            println("Файл с квестами не найден. Будет создан новый.")
        }
    }

    fun start(hero: Hero? = null) {
        while (true) {
            println("\n=== МЕНЮ ТОРГОВЦА $name ===")
            println("1 - Добавить квест")
            println("2 - Показать все квесты")
            println("3 - Взять квест (удалить из списка)")
            if (hero != null) {
                println("4 - Показать активные квесты героя")
                println("5 - Завершить квест героя")
            }
            println("6 - Сохранить квесты в файл")
            println("7 - Загрузить квесты из файла")
            println("0 - Выйти")
            print("Ваш выбор: ")

            when (readln()) {
                "1" -> addNewQuest()
                "2" -> showAvailableQuests()
                "3" -> takeQuest(hero)
                "4" -> hero?.showActiveQuests()
                "5" -> completeQuestForHero(hero)
                "6" -> saveQuestsToFile()
                "7" -> {
                    loadQuestsFromFile()
                    showAvailableQuests()
                }
                "0" -> {
                    println("Выход из меню торговца.")
                    break
                }
                else -> println("Некорректный ввод. Попробуйте снова.")
            }
        }
    }

    private fun addNewQuest() {
        println("Введите название квеста:")
        val title = readln()
        println("Введите длительность (часы):")
        val duration = readln().toIntOrNull() ?: 1
        println("Введите награду (золото):")
        val reward = readln().toIntOrNull() ?: 10
        println("Введите сложность:")
        val difficulty = readln()

        println("Выберите тип квеста:")
        QuestType.values().forEachIndexed { index, type ->
            println("  ${index + 1}. ${type.description} (${type.name})")
        }
        print("Введите номер типа: ")

        val typeIndex = readln().toIntOrNull()
        val type = if (typeIndex != null && typeIndex in 1..QuestType.values().size) {
            QuestType.values()[typeIndex - 1]
        } else {
            println("Неверный тип квеста, будет установлен тип DELIVERY.")
            QuestType.DELIVERY
        }

        val quest = Quest(title, duration, reward, difficulty, type)
        addQuest(quest)
    }

    private fun takeQuest(hero: Hero?) {
        showAvailableQuests()
        if (quests.isNotEmpty()) {
            println("Введите номер квеста для взятия:")
            val index = readln().toIntOrNull()
            if (index != null && index in 1..quests.size) {
                val quest = giveQuest(index)
                quest?.let {
                    hero?.takeQuest(it)
                    println("Квест '${it.title}' выдан.")
                }
            } else {
                println("Неверный номер квеста.")
            }
        }
    }

    private fun completeQuestForHero(hero: Hero?) {
        hero?.showActiveQuests()
        println("Введите номер квеста для завершения:")
        val index = readln().toIntOrNull()
        if (index != null && hero != null) {
            // В реальной реализации здесь была бы логика выбора квеста из списка героя
            println("Квест завершён (в учебных целях).")
        }
    }
}