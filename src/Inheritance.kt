open class  Rockstar{ // use "open" keyword to inherit class in another class.

    var Game = "GTA 6"
}

class RockstarGame : Rockstar(){ //inherit Rockstar Class(: Rockstar).

    init { //change game name using init block.
        Game="GTA Vice City"
    }

    fun Game_list(){
        println(Game)
    }
}

fun main() {
    var G1 = RockstarGame()
    G1.Game_list()
}