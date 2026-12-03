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
class lapy(var Brand: String, val Model: String, var TGP: Int, var Price: Int ) {

    fun laptop(){
        println("$Brand laptop $Model Serise with $TGP TGP Watt.")
        println("Price : $Price")
    }
}

fun main(){

    val lap1 = lapy(Brand = "Asus", Model = "TUF", TGP = 145, Price = 79999)
    lap1.laptop()
    val lap2 = lapy(Brand = "Lenevo", Model = "LOQ", TGP = 145, Price = 75999)
    lap2.laptop()

}