fun main() {
//listOf ek fixed immutable list hai.
    val games = listOf("GTA VI", "Cyberpunkkkk", "Elden Ring")

//    games.forEach { game ->
//        println("Game: $game")
//    }

    val longNameGames = games.filter { it.length > 10 } // filter the element.
    println(longNameGames)

// mutableListOf is dynamic list we can change it.
//    val pendinglist = mutableListOf("Red Dead 2", "BlackMyth", "God Of War")
//    println(games[1])
//    pendinglist.add("Last Of Us") // add the element at last
//    println(pendinglist.first()) //show .first element from list.
//    println(pendinglist.last()) //show .last element from list.
//    pendinglist.remove("Red Dead 2")
//    println("List size is $games.size") //show .size of list.
//    println(pendinglist)



}