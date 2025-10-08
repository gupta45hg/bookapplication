package com.example.kotlon_learn.KotlinAssinment

fun main () {

    var age: String? = readLine()

   if (age != null) {
        if (age >= 60.toString()) {

            println("you are a senior citizen")

        } else{
            println("you are not a senior citizen")

        }
    }
}