//we use null safety to privent crash.
fun main(){

//    var brand: String = "Asus"
//// brand = null   // Error Ye null nahi ho sakta.
//
//    var discountCode: String? = "SAVE10"
//    discountCode = null  // OK kyunki String? hai.
//
//    println("$brand, $discountCode")
//
//    val name: String? = null
//    println(name)

//Elvis Operator (?:) Default Value.
    // var game : String? = "GTA Vi"
    // var game : String? = null
    // var gameName = game ?: "Vice City" // Default Value.

    // println("The Game is $gameName")


// ?.let { } tabhi use hota hai jab value null nahi hai.

    var gameType : String? ="AAA"
//    var gameType : String? =null // value agar null hai to execute nhi hoga.
    gameType?.let{
        println("The Game Type is $gameType.")
    }


}