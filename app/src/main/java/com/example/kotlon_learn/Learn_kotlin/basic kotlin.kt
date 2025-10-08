package com.example.kotlon_learn.Learn_kotlin

fun main() {
    val factro=fact(5)
println("factorial of five is:$factro")
}
fun fact(n: Int):Int{
    var sum =1
    var m =n
    while (m!=0){
       sum=sum*m
        m--
    }
    return sum
}

