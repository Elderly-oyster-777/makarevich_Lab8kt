package characters

import world.Quest

class Hero(val name: String) {
    private val activeQuests = mutableListOf<Quest>()
    private val completedQuests = mutableListOf<Quest>()
    var gold: Int = 100

    fun takeQuest(quest: Quest) {
        activeQuests.add(quest)
        println("$name взял квест: ${quest.title}")
    }

    fun completeQuest(quest: Quest) {
        if (activeQuests.remove(quest)) {
            completedQuests.add(quest)
            gold += quest.reward
            println("$name завершил квест: ${quest.title}")
            println("Награда: ${quest.reward} золота. Всего золота: $gold")
        }
    }

    fun showActiveQuests() {
        println("Активные квесты $name:")
        if (activeQuests.isEmpty()) {
            println("  (нет активных квестов)")
        } else {
            activeQuests.forEachIndexed { index, quest ->
                println("  ${index + 1}. ${quest.title} (${quest.questType.description})")
            }
        }
    }

    fun showCompletedQuests() {
        println("Завершённые квесты $name:")
        if (completedQuests.isEmpty()) {
            println("  (нет завершённых квестов)")
        } else {
            completedQuests.forEachIndexed { index, quest ->
                println("  ${index + 1}. ${quest.title} (${quest.questType.description})")
            }
        }
    }
}