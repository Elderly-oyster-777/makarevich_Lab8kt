import world.Quest
import world.QuestType

fun main(){
   val trader = Trader(name = "Ральф")

    trader.addQuest(Quest(title = "Собрать травы", duration = 2, reward = 50, difficulty = "Лёгкий", QuestType.DELIVERY))
    trader.addQuest(Quest(title = "Убить волков", duration = 3, reward = 100, difficulty = "Средний", QuestType.ELIMINATION))
    trader.showAvailableQuests()
    val selectedQuest = trader.giveQuest(index = 1)
    selectedQuest.describe()

}
