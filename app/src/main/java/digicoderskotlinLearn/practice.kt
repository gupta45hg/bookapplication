package digicoderskotlinLearn

import androidx.compose.ui.text.buildAnnotatedString
import kotlin.math.PI

fun main() {

// 1.   //leap year check
//    println("Enter Your year")
//
//    val year = readLine()!!.toInt()
//
//    if ((year % 400 ==0) || (year % 4 == 0 && year % 100 !=0)){
//
//        println("$year is a leap year")
//
//    }else{
//        println("$year Not A leap year")
//    }

    //  2. electricity bill calculator


//        println("Enter your Electricity Unit")
//        val unit = readLine()!!.toInt()
//
//        var total = 0
//
//        if (unit <= 100) {
//            total = unit * 5
//        } else if (unit <= 300) {
//            total = (100 * 5) + (unit - 100) * 7
//        } else {
//            total = (100 * 5) + (200 * 7) + (unit - 300) * 10
//        }
//
//        println("Total Bill = $total")


//3. Income tax Calculator
//
//    println("Enter your Annual Income ")
//    val income = readLine()!!.toDouble()
//
//    var tax = 0.0
//
//    when {
//        income < 250000 -> {
//            tax = 0.0
//            println("Income = $income No Tax")
//        }
//        income <= 500000 -> {
//            tax = (income - 250000) * 0.05
//            println("Income = $income Tax = 5% of (Income - 2.5L) = $tax")
//        }
//        income <= 1000000 -> {
//            tax = (250000 * 0.05) + (income - 500000) * 0.20
//            println("Income = $income  Tax = (2.5L–5L → 5%) + (Income - 5L → 20%) = ₹$tax")
//        }
//        else -> {
//            tax = (250000 * 0.05) + (500000 * 0.20) + (income - 1000000) * 0.30
//            println("Income = $income → Tax = (2.5L–5L → 5%) + (5L–10L → 20%) + (Above 10L → 30%) = ₹$tax")
//        }
//    }

    // 4. ATM Withdrawal

//    println("Enter your balance")
//
//    var balance = readLine()!!.toInt()
//
//    println("Enter your Withdrawal Amount")
//
//    val withdrawalAmount = readLine()!!.toInt()
//
//    if (withdrawalAmount <= balance && withdrawalAmount % 500 == 0){
//
//        println("Transection successfully")
//
//    }else{
//        println("Transection Failed")
//    }
//
//    println("your account balance is : ${balance-withdrawalAmount}")
//

//task 5 // triangle validity

//        println("Enter 3 sides of triangle:")
//
//        val a = readLine()!!.toInt()
//        val b = readLine()!!.toInt()
//        val c = readLine()!!.toInt()
//
//
//        if (a + b > c && a + c > b && b + c > a ) {
//
//            println("Triangle is valid")
//
//            if (a == b && b == c) {
//                println("Equilateral Triangle ")
//            } else if (a == b || b == c || a == c) {
//                println("Isosceles Triangle ")
//            } else {
//                println("Scalene Triangle ")
//            }
//        } else {
//
//            println("Not a valid triangle ")
//        }
//




    //6.: Student Result System

//    println("Enter your first subject marks")
//
//    var firstSub = readLine()!!.toDouble()
//
//    println("Enter your second subject marks")
//
//    var SecondSub = readLine()!!.toDouble()
//
//    println("Enter your third subject marks")
//
//    var thirdSub = readLine()!!.toDouble()
//
//    println("Enter your four subject marks")
//
//    var fourthSub = readLine()!!.toDouble()
//
//    println("Enter your fifth subject marks")
//
//    var fifthSub = readLine()!!.toDouble()
//
//    var average : Double = (firstSub+SecondSub+thirdSub+fourthSub+fifthSub)/5
//
//   when(average){
//       in 90.0..100.0 -> println("Excellent ")
//
//       in 75.0..89.99 -> println("Very Good ")
//
//       in 50.0..74.99 -> println("Good ")
//
//       in 33.0..49.99 -> println("Pass ")
//
//       in 0.0..32.99 -> println("Fail ")
//
//       else -> println("Invalid Marks ")
//
//   }


    // 8. ATM PIN Validation

//    println("Enter Your Atm pin Number")
//
//    val AtmPin = readLine()
//
//
//
//    if (AtmPin?.length ==4 ){
//       println("valid Pin")
//    }else{
//        println("invalid pin")
//    }

    // task 9 . Menu Driven program

    println("Slect your MENU ")
    println("1 -> Area of Circle ")
    println("2 -> Area of Square")
    println("3 - > Area of Rectangle")

    var SelecetMenu = readLine()!!.toInt()

    when(SelecetMenu){
        1 -> {
            println("your Chose the menu ${SelecetMenu} ")
            println("Enter your Circle radius")
            var r  = readLine()!!.toInt()
            println("Area of Circle = ${PI * r *r}")
        }

        2 -> {
            println("your Chose the menu ${SelecetMenu} ")
            println("Enter your Square Side ")
            var s  = readLine()!!.toInt()
            println("Area of Square  = ${s*s}")
        }

        3 -> {
            println("your Chose the menu ${SelecetMenu} ")
            println("Enter your Rectangle Sides")
            var l  = readLine()!!.toInt()
            var b = readLine()!!.toInt()
            println("Area of Rectangle  = ${l*b}")
        }
    }





// 10. task Shopping Mall discount
//    println("Enter your Bill Amount")
//
//    val billAmount = readLine()!!.toInt()
//
//    when {
//        billAmount >= 5000 -> println("Your Discount is :${(billAmount * 20) / 100}")
//        billAmount in 3000..4999 -> println("Your Discount is :${(billAmount * 15) / 100}")
//        billAmount in 1000..2999 -> println("Your Discount Is :${(billAmount * 10) / 100}")
//        billAmount > 1000 -> println("No Discount")
//
//
//    }
    }









