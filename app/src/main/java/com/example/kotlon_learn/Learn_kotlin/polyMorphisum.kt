package com.example.kotlon_learn.Learn_kotlin

// polyMarphisum means  many form ye do prakar ke hote hai 1.compilationtime(MethodOverloading) 2. RunTime(OverRiding)


////2.RunTime (OverRiding)

open class Animal(){
    open fun speak(){
        println("make a sound")
    }
}

class Dog: Animal(){

    override fun speak(){
        println("woof , woof")
    }
}

fun main() {
    var animal= Animal()
    animal.speak()

    var dog =Dog()
    dog.speak()

}







////1.compilationtime (methodOverloading)
//class Dummy(){
//
//    fun print(){
//        println("Hello 😊")
//    }
//
//    fun print(name: String){
//        println("This is what i want to print $name")
//
//    }
//
//    fun println(name: Int) {
//        println("This is what i want to print $name")
//    }
//}
//
//fun main() {
//
//    var dummy = Dummy()
//    dummy.print()
//    dummy.print("harshit")
//    dummy.println(455)
//
//}