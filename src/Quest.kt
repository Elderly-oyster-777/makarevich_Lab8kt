class Quest(
    title: String,
    val duration: Int,
    reward: Int,
    val difficulty: String,
    val questType: QuestType): Mission(title, reward)
{
    override fun describe() {
        println("Квест "$title" на $duration часов, сложность $difficulty, награда: $reward золотых")
        println("Тип квеста: ${questType.description}")
    }

    fun printInfo() {
        println("название квеста: $title")
        println("тип квеста: ${questType.description}")
        println("время выполнения: $duration ч.")
        println("награда: $reward золотых")
        println("уровень сложности:$difficulty")
    }