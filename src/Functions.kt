fun main(){

//    game("Uncharted")
//    game("GTA VI")
//    GameType("GTA VI", Gtype = "AAA")
//
//    val percentage = CalPercent(mark = 250, TotalMark = 400)
//    println("Your Percentage is ${percentage}")

    greet()
    greet(type = "Action")
    greet(Price = 4999, Discount = 3999f)
}


//fun game(Gname: String) {
//    println("Welcome to the Game of : $Gname")
//}
//
//fun GameType(Gname: String, Gtype: String) {
//
//    println("$Gname is $Gtype Type of Game")
//}
//
//fun CalPercent(mark: Int, TotalMark: Int): Float{
//    return (mark.toFloat() / TotalMark) * 100
//}

// Function Overloading.
fun greet(){
    println("Hey Samul")
}

fun greet(type:String){
    println("Game Type : $type")
}

fun greet(Price: Int, Discount: Float){
    println("Price: $Price & Discount_Price: $Discount")
}