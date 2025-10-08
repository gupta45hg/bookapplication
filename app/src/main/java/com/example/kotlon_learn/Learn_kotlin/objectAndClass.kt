package com.example.kotlon_learn.Learn_kotlin

fun main() {

    val house = MyHouse(4, 8, 4)
    house.pillar()
    house.rooms()
    house.windos()

    val dipakHouse = MyHouse(10,20,10)
    print("this is deepak house \n")

    dipakHouse.pillar()
    dipakHouse.rooms()
    dipakHouse.windos()
}

class MyHouse(
    val totalRooms: Int,
    val totalWindos: Int,
    val totalPillar: Int
) {

    fun pillar() {
        println("In my house there are $totalPillar ")
    }

    fun rooms() {
        println("In my house there are $totalRooms")
    }

    fun windos() {
        println("In my house there are $totalWindos")
    }
}