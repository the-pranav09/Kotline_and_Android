//class Bike{
//
//    var name = ""
//    var cc = 0
//    var Price = 0f
//
//    fun ADV_bikes(){
//        println("$name is Best ADV Bike Under The $Price lakh Price.")
//    }
//
//    fun Feature(){
//        println("Feature : Dual Channel ABS & Traction Control.")
//    }
//}
//
//fun main(){
//
//    val B = Bike() // create the object & constructor.
//
//    B.name = "Xpuls"
//    B.cc = 200
//    B.Price = 1.89f
//    println("${B.name} ${B.cc}cc")
//    B.ADV_bikes()
//    B.Feature()
//
//    val B2 = Bike()
//
//    B2.name = "V-Strom"
//    B2.cc = 250
//    B2.Price = 2.05f
//    println("${B2.name} ${B2.cc}cc")
//    B2.ADV_bikes()
//
//}

//class Bikes{
//
//    var name = ""
//    var cc = 0
//    var type = ""
//    var feature = ""
//    var color = ""
//    var Price = 0f
//
//    fun best_bike(){
//        println("${name} Price ${Price}lakhs.")
//        println("Relly $type")
//    }
//
//    fun sport_bike(capacity: Int){
//        cc = capacity
//        println("$name")
//        println("$cc cc")
//        println("$type edition.")
//    }
//}
//
//fun main(){
//
//    val B1 = Bikes()
//    B1.name="Xpuls"
//    B1.Price=1.89f
//    B1.type="ADV"
//    B1.best_bike()
//
//    val B2 = Bikes()
//    B2.name="Aprilia RS"
//    B2.type="Sport"
//    B2.sport_bike(capacity = 457) //pass argument.
//}


//Class Function & Constructor.
// Primary Constructor.
//class Lapy(var brand: String, val model: String, var tgp: Int, var price: Int ) {
//
//    fun laptop(){
//        println("$brand laptop $model Series with $tgp TGP Watt.")
//        println("Price : $price")
//    }
//}
//
//fun main(){
//
//    val lap1 = Lapy(brand = "Asus", model = "TUF", tgp = 145, price = 79999)
//    lap1.laptop()
//    val lap2 = Lapy(brand = "Lenovo", model = "LOQ", tgp = 145, price = 75999)
//    lap2.laptop()
//
//}


// use of inti block.
//class Car(var brand: String){
//
//    var formatteName =""
//
//    init {
//        formatteName = brand.uppercase()
//        print(formatteName)
//    }
//}
//
//fun main() {
//    val car1 = Car(brand = "BMW")
//}


// Data Class.
//data class Games(
//
//    var Gname : String,
//    var Gprice: Int,
//    var Gtype: String
//)
//
//fun main(){
//
//    var g1 = Games("Spider-Man", 2999, "AAA")
//    println(g1)
//
//    var offer = g1.copy(Gprice = 1999) //Change the value and create new oblject.
//    println(offer)
//
//    var (Gname, Gprice, Gtype) = g1
//    println("$Gname Price: ₹$Gprice")
//}

// Lambda().

fun main(){
    var add: (Int, Int) -> Int = {a,b -> a+b}
    println(add(4, 20))

    var square: (Int) -> Int = {a -> a*a}
    println(square(3))
}