import world.Quest
import world.QuestType
import characters.Trader
import characters.Hero

fun main() {
    println("=== ЛАБОРАТОРНАЯ РАБОТА №8 ===")

    // Задание 1: Создание квестов с разными типами
    println("\n--- Задание 1: Создание квестов ---")

    val quests = listOf(
        Quest("Сопроводи торговца до деревни", 4, 120, "Средний", QuestType.ESCORT),
        Quest("Исследовать тёмный лес", 6, 200, "Высокий", QuestType.EXPLORE),
        Quest("Доставить письмо королю", 2, 80, "Лёгкий", QuestType.DELIVERY),
        Quest("Победить дракона", 10, 500, "Очень высокий", QuestType.BOSSFIGHT),
        Quest("Уничтожить бандитов", 5, 150, "Средний", QuestType.ELIMINATION)
    )

    quests.forEach { quest ->
        println("\n---")
        quest.printInfo()
    }

    // Функция для вывода квестов типа EXPLORE
    fun printExploreQuests(quests: List<Quest>) {
        println("\n--- Квесты типа EXPLORE ---")
        val exploreQuests = quests.filter { it.questType == QuestType.EXPLORE }
        if (exploreQuests.isEmpty()) {
            println("Квестов типа EXPLORE не найдено.")
        } else {
            exploreQuests.forEach { it.describe() }
        }
    }

    printExploreQuests(quests)

    // Задание 2: Работа с Trader и файлами
    println("\n\n--- Задание 2: Работа с Trader ---")

    val hero = Hero("Артур")
    val trader = Trader("Ральф")

    // Добавляем начальные квесты
    quests.forEach { trader.addQuest(it) }

    // Сохраняем в файл
    println("\n--- Работа с файлами ---")

    // Демонстрация работы с файлами (To-Do менеджер)
    val todoFile = java.io.File("todo_demo.txt")

    println("Демонстрация записи в файл:")
    todoFile.writeText("Первая задача\n")
    todoFile.appendText("Вторая задача\n")
    todoFile.appendText("Третья задача\n")

    println("Содержимое файла:")
    println(todoFile.readText())

    println("\nЧтение построчно:")
    todoFile.readLines().forEachIndexed { index, line ->
        println("${index + 1}. $line")
    }

    // Запуск меню торговца
    println("\n--- Запуск меню торговца ---")
    trader.start(hero)

    // Дополнительная демонстрация
    println("\n--- Состояние героя ---")
    hero.showActiveQuests()
    hero.showCompletedQuests()
    println("Золото героя: ${hero.gold}")
}