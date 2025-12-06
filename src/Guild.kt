package world

import Quest

fun main(){
    val quest = Quest(
        title ="сопровождение торговца",
        duration = 4,
        reward = 120,
        difficulty = "средняя",
        QuestType.Escort
    )
    quest.printInfo()
}