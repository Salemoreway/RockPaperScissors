package com.example.game

import java.util.Locale

fun main() {
//    val rock = "Rock"
//    val paper = "Paper"
//    val scissors = "scissors"
//    var pap = "a"
//    println("$pap b")
    var valueOfComputer = ""
    var valueOfUser = ""



    while(valueOfUser != "scissor" &&
        valueOfUser !=  "rock" &&
        valueOfUser != "paper"){
        println("Write rock, Scissor, Paper")
        valueOfUser = readLine()?.lowercase() ?: " "

    }

    val randomValue = (1 .. 3).random()
    when (randomValue) {
        1 -> {
            valueOfComputer = "Rock"
        }
        2 -> {
            valueOfComputer = "Scissor"
        }
        else -> {
            valueOfComputer = "Paper"
        }
    }
    println(valueOfComputer)
    if(valueOfUser == "Scissor" && valueOfComputer == "Paper" ){
        println("you win")
    }else if (valueOfUser == "Paper" && valueOfComputer == "Rock") {
        println("you win")
    }else if (valueOfUser == "Rock" && valueOfComputer == "Scissor"){
        println("you win")
    }else if (valueOfUser == valueOfComputer){
        println("draw")
    } else {
        println("you lost")
    }
}
