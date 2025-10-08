package digicoderskotlinLearn

//2.  secondry constractor

class car{
    var model : String
    var price : Int
    val color : String


    constructor(model : String , price : Int){
        this.model = model
        this.price = price
        this.color = ""
    }

    constructor(model : String , price : Int , color : String){

        this.model = model
        this.price = price
        this.color = color

    }
}


fun main() {
//    var myobj = car()
}














//1.primary constractor
//
//fun main() {
//
//    var myobj = students(45,55)
//    myobj.displayinfo()
//}
//
//class students(var a : Int , var b: Int ){
//    fun displayinfo(){
//        println(a+b)
//    }
//}