//package com.example.kotlon_learn.Learn_kotlin
//
//import android.R.attr.name
//
//open class Animal(protected var name: String){
//
//   protected fun makeSound(){        //protected means usi ke class ya sub class me use kar sakte ho
//        println("$name make sound  ")
//    }
//}
//
//class Dog(name: String): Animal(name){
//     fun bark(){
//        println("$name is barking")
//        makeSound()
//    }
//}
//
//fun main() {
//    var aimal= Animal("lion")
//
//
//
//    var dog = Dog("puppy")
//    dog.bark()
//
//
//}
//
//
//
//
//
//
//
//
//
////
//// class BankAccount(Intialbalance: Double) {
////
////
////   private var _balance: Double = Intialbalance
////
//////    fun getBalance(){
//////        println(" $balance")
//////    }
////
////    fun getBalance()="$_balance"
////
////    fun deposit(amount: Double) {
////        _balance += amount
////        println("Deposite $amount . New balance : $_balance")
////    }
////
////    fun withdrawal(amount: Double) {
////        if (_balance >= amount) {
////            _balance -= amount
////            println("withdrawal $amount , New balance Is $_balance")
////        } else {
////            println("you have not more money that you want")
////        }
////
////    }
////}
////
////   fun main() {
////
////    var bankAccount = BankAccount(5000.00)
////    bankAccount.getBalance()
////    bankAccount.deposit(5000.00)
////    bankAccount.getBalance()
////    bankAccount.withdrawal(5000.00)
////    bankAccount.withdrawal(6000.0)
////
////
////}