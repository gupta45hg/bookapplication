package digicoderskotlinLearn

import android.R
import android.R.attr.name

//
//fun main() {
//    var myobj = Person()
//    println(myobj.name)
//    println(myobj.country)
////    println(myobj.age)
//}
//
//
//class Person{
//    public var name = " Harshit"
//    private  var age = 20
//    protected  var qualification = "BCA"
//    internal val country = "india"
//
//}

//protected

open class Person {
    var name = "Harshit Gupta"
    protected  var age = 18
    private var country = "India"
    internal  var qualification = "BCA"


    fun info(){
        println("hi ${R.attr.name} your age is $age")
    }
}

class Employee : Person(){

}


