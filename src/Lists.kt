fun main() {
//listOf ek fixed immutable list hai.
    val games = listOf("GTA VI", "Cyberpunkkkk", "Elden Ring")

//    games.forEach { game ->
//        println("Game: $game")
//    }

//    val longNameGames = games.filter { it.length > 10 } // filter the element.
//    println(longNameGames)

//    val upperGames = games.map { it.uppercase() } // Convert in upper_case.
//    println(upperGames)

// mutableListOf is dynamic list we can change it.
//    val pendinglist = mutableListOf("Red Dead 2", "BlackMyth", "God Of War")
//    println(pendinglist[1])
//    pendinglist.add("Last Of Us") // add the element at last
//    println("List size is ${pendinglist.size}") //show .size of list.
//    pendinglist.add(1,"Flight") //add the element in specific index position.
//    println(pendinglist.first()) //show .first element from list.
//    println(pendinglist.last()) //show .last element from list.
//    pendinglist.remove("Red Dead 2")
//    pendinglist[2] = "Hit Man"
//    println(pendinglist)


//mapOf().
//    var gamelist = mapOf(
//        "GTA v" to 5999,
//        "Last Of Us" to 6999,
//        "NFS Unbound " to 4999
//    )
//
//    println(gamelist["Last Of Us"]) //show the value of key.
//    println(gamelist["NFS Unbound"] ?: 0) //Null safety and set default value.
//    println(gamelist.keys)
//    println(gamelist.values)


//mutableMapOf().
    var gamelist = mutableMapOf(
        "GTA v" to 5999,
        "Last Of Us" to 6999,
        "NFS Unbound" to 4999
    )

    println(gamelist)
    gamelist["Stray"] = 2999
    gamelist["GTA v"] = 3999
    gamelist.remove("NFS Unbound")
    println(gamelist)

    gamelist.forEach {(game, price) ->
        println("$game: $price")
    }
}