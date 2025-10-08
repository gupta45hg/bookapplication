package com.example.kotlon_learn.Learn_kotlin

//multi level ineritace
open class Vahcils(){

    fun engin(){
        println("vahcils have a engin")
    }

   fun run(){
        println("Vehcils is running")
    }

}

open class Car1(name: String) : Vahcils(){

    fun color(){
        println("car is red")
    }

}

class SportsCar(): Car1("BMW") {

    fun speed(){
        println("Speed is fast")
    }

}

fun main() {
    val sportsCar= SportsCar()
    sportsCar.speed()
    sportsCar.color()
    sportsCar.engin()
    sportsCar.run()
}

//hybrid ihnheritace

//
//open class Animal(var name: String) {
//
//    fun sleep() {
//        println("$name sleeps")
//
//    }
//    fun eat() {
//        println("$name eats")
//    }
//}
//
//class Dog(name: String) : Animal(name) {
//    fun bark() {
//        println("$name barks")
//    }
//
//}
//class Cat(name: String) : Animal(name) {
//    fun meow() {
//        println("$name meows")
//    }
//}
//
//fun main() {
//    val dog = Dog("Buddy")
//    val cat = Cat("Whiskers")
//
//    println("Dog Activity")
//    dog.eat()
//    dog.bark()
//    dog.sleep()
//
//    println("cat Activitiy")
//
//    cat.meow()
//    cat.sleep()
//    cat.eat()
//}
