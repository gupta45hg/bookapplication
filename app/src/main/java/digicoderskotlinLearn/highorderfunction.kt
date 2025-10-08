package digicoderskotlinLearn

import digicoderskotlinLearn.calculate
import java.lang.Math.pow
import kotlin.math.PI
import kotlin.math.pow
import kotlin.math.sqrt




fun main() {
//
//    var x = readLine()!!.toDouble()
//
//    var y = readLine()!!.toDouble()
//
//    val areaofrectangle =calculate(x, y, {x,y -> x+y})
//    println("Area of rectangle is : $areaofrectangle")
//    val perimeter =calculate(x,y ){x,y -> 2*(x+y)}
//    println("Perimeter of rectangle is:$perimeter")
//    val diagonal =calculate(x,y, {x,y -> sqrt(x*x+y*y) })
//    println("Diagonal of rectangle is : $diagonal")

//    var amount = 10000.0
//
//    var intrest = 0.005
//    println("Your amount is $amount")
//
//    var creditamount = readLine()!!.toDouble()
//
//    var debitamount = readLine()!!.toDouble()
//
//    amount= bankTransection(amount){amo -> amo+creditamount}
//
//    println("your  balance is $amount")
//
//    amount = bankTransection(amount){amo -> amo-debitamount}
//    println("your Current balance is $amount")
//
//    amount = bankTransection(amount){amo->amo+(amo*intrest)}
//    println("Your current balance is $amount")

//    var userInput = readLine()!!.toInt()
//
//    var fact =normalfactorial(userInput)
//    println(fact)

    //task 2

//

    //task3
//
//    println("Enter your celsius value:")
//    val value = readLine()!!.toDouble()
//    println("Enter your Fahrenheit value:")
//    val Fvalue=readLine()!!.toDouble()
//    println("Enter your Kelvin value:")
//    val Kvalue=readLine()!!.toDouble()
//
//    val cTf=convertTemperature(value){v-> (v*9/5)+32}
//    println("Celsius to Fahrenheit: $cTf")
//
//    val cTk=convertTemperature(value){v-> v + 273.15}
//    println("Celsius to kelcin: $cTk")
//
//    val fTc=convertTemperature(Fvalue){f->(f-32)*5/9}
//    println("Fahrenheit to Celsius: $fTc")
//
//    val kTc=convertTemperature(Kvalue){k-> k - 273.15}
//    println("kelvin to celsium: $kTc")

    //Task 5

//    val grade = listOf(88.5,175.2,60.0,190.0,95.0)
//    println("list of marks is : $grade")
//    println("asuming percent in 200 number")
//    val percentage = gradeCalculator(grade){g->(g*100)/200}
//    println("Your percentage is : $percentage")
//
//    println("assuming cgpa out of 10")
//    val cgpa = gradeCalculator(grade){g->(g/10)}
//    println("your CGPA is : $cgpa")
//
//    val letterGrades = gradeCalculatorString(grade) { g ->
//        val pct = (g * 100) / 200   // percentage per mark
//        when (pct) {
//            in 90.0..100.0 -> "A+"
//            in 80.0..89.99 -> "A"
//            in 70.0..79.99 -> "B"
//            in 60.0..69.99 -> "C"
//            in 50.0..59.99 -> "D"
//            else -> "F"
//        }
//    }
//    println("Letter Grades: $letterGrades")

    //Task 7

//    println("Enter Your prize:")
//
//    val prices=readLine()!!.toInt()
//
//    val discount = totalPrize(prices){p-> (p*5)/100}
//    println("Your Discount is : $discount")
//
//    val taxes = totalPrize(prices){p->(p*10)/100}
//    println("your tax Discount is : $taxes")
//
//    val coupons = totalPrize(prices){p-> 50}
//    println("apply coupons code Discount is : $coupons")
//
//    val totaldiscount= discount+taxes+coupons
//
//    println("Final prize of your product is ${prices-totaldiscount}")
//

//    Task 10 - Advanced Calculator

//    println("Enter Your First Number :")
//    val fNum= readLine()!!.toDouble()
//
//    println("Enter Your Second Number :")
//    val sNum= readLine()!!.toDouble()
//
//    val add = calculator(fNum,sNum){x,y->x+y}
//    println("the sum of number is : $add")
//    val sub = calculator(fNum,sNum){x,y->x-y}
//    println("sub of number is : $sub")
//    val multi = calculator(fNum,sNum){x,y->x*y}
//    println("mul of two number is : $multi")
//    val division = calculator(fNum,sNum){x,y->x/y}
//    println("division of two num is : $division")
//    val modules = calculator(fNum,sNum){x,y->x%y}
//    println("modules of two number is : $modules")
//    val power = calculator(fNum,sNum){x,y-> pow(x,y) }
//    println("power of two number is $power")






}

//task 1

fun calculate(a: Double, b: Double, operation:(Double, Double) -> Double): Double {

    return operation(a,b)

}

//task 2
fun calculateForRadii(radii: List<Double>, operation: (Double) -> Double): List<Double> {
    return radii.map { radius -> operation(radius) }
}
//task3
fun convertTemperature(value: Double, conversion: (Double) -> Double): Double {
    return conversion(value)
}
//task 4
fun bankTransection(amount: Double , transection:(Double)-> Double):Double{
    return transection(amount)
}

//Task 5
fun gradeCalculator(marks: List<Double>, operation: (Double) -> Double): List<Double> {
    return marks.map { grade -> operation(grade) }
}

//task 6
fun gradeCalculatorString(marks: List<Double>, operation: (Double) -> String): List<String> {
    return marks.map { grade -> operation(grade) }

fun normalfactorial(number : Int): Int{
    var result : Int = 1
    for (i in 1..number){
        result *=i
    }
    return result
}}


//task 7

fun totalPrize(prices:Int , operation:(Int)-> Int):Int{
    return operation(prices)
}

//Task 8

//Task 9

//fun primenumber(number : Int) :Boolean{
//    if(number <=1){
//        return false
//    }
//}



//fun checkNumber(number:Int , operation:(Int)->Int): Int {
//    return operation(number)
//}

fun calculator(fnum:Double , snum:Double,operation:(Double, Double)->Double):Double{
    return operation(fnum,snum)

}



//ajj ka

fun armsstrongnumber(number:Int):Boolean{
    var digits = number.toString().length
    var sum = 0
    var temporary = number
    while(temporary > 0){
        var digit = temporary % 10
//        sum += Math.pow(digit.toDouble(),digit.toDouble())
        temporary /=10
    }
    return sum == number
}




