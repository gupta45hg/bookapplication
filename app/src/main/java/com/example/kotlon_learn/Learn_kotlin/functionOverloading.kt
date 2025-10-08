package com.example.kotlon_learn.Learn_kotlin

import android.annotation.SuppressLint

fun main() {
    game(400)
    game(400, 100)
    game(400, 100, "10:20")
    add(20, 56, 52)
}

fun game(score: Int) {
    println(score)
}

fun game(score: Int, bonse: Int) {
    println(score + bonse)
}

fun game(score: Int, bonse: Int, timelimit: String) {
    println("$score+$bonse $timelimit")
}

@SuppressLint("SuspiciousIndentation")
fun add(first: Int, second: Int, third: Int): Unit {
    val all = print(first + second + third)
    return all
}