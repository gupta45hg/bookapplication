package com.example.kotlon_learn.Learn_kotlin


fun main() {
// var marks =arrayOf(85,90,45,46,80)
//    println("sabhi ke marks hai :")
//    for (allmarks in marks){
//        println(allmarks)
//    }
//
//    val higestmarks=marks.maxOrNull()
//    print("higestmarks in the class is $higestmarks")
    val result = calculator(10, 5, '+')
    println("Result: $result")
}
fun calculator(num1: Int, num2: Int, operator: Char): Int {
    return when (operator) {
        '+' -> num1 + num2
        '-' -> num1 - num2
        '*' -> num1 * num2
        '/' -> if (num2 != 0) num1 / num2 else 0
        else -> 0
    }
}




