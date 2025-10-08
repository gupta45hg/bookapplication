package com.example.kotlon_learn.Learn_kotlin

//interface ka use kar ke bhi hum bina abstract keyword ko lagaye hum fun ko abstract bana sakate hai & interFace ke ander constracter nhi hota hai

interface Speaker{

    fun speak()

}

interface Listener{
    fun listen()
}

class Person(): Speaker, Listener{
    override fun speak() {
        println("I am Speaking")
    }

    override fun listen() {
        TODO("Not yet implemented")
    }

}

fun main() {

    val person = Person()
    person.speak()
}




///second example

//abstract class Vahicals(var name: String){
//
//    abstract fun color() //har vahicals ka color alag alag hota hai isiliye isse abstract fun me banaya gaya hai takhi har class override karke apna specific color de sake
//
//    fun name(){
//        println("car name is $name")
//    }
//}
//
//class Car(name: String): Vahicals(name){
//
//    override fun color() {
//        println("car is red")
//    }
//
//}
//
//class Bike(name: String): Vahicals(name){
//
//    override fun color() {
//        println("Bike color is red")
//    }
//
//}
//
//fun main() {
//
//
//    var myCar=Car("BMW")
//    myCar.color()
//    myCar.name()
//
//
//    var myBike =Bike(name = "ct100")
//    myBike.name()
//    myBike.color()
//
//}







//first example

//
// abstract class Father(var name : String){
//
//    fun car(){
//        println("fathers have $name car")
//    }
//
//    abstract fun sportsCar()
//     abstract fun house()
//}
//
//
//
// class Child(name: String): Father(name){
//    override fun sportsCar() {
//        println("child's sports car")
//    }
//
//     override fun house() {
//         TODO("Not yet implemented")
//     }
//
// }
//
//fun main() {
//    var child = Child("nano")
//    child.car()
//    child.sportsCar()
//}
//
//


