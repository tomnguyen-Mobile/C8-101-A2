package com.mdi2.c8_101_a2

fun main(){
    val schoolName: String = "SDGKU"
    var myAge = 50

    println(schoolName)
    println(myAge)

    myAge = 32
    println(myAge)

    // CHALLENGE 1 SESSION 2
    val yourCountry: String = "CA, USA"
    val currentCourse: String = "MDI2"

    println(yourCountry)
    println(currentCourse)

    val birthYear: Int = 1992
    var favoriteFood : String = "Chick Wings"

    println(birthYear)
    println(favoriteFood)

    favoriteFood = "Pizza"

    println(favoriteFood)

    val colors: List<String> = listOf("Red", "Blue", "Yellow")
    println(colors)

    var name: String = "Tom"
    var cohort: Int = 8
    var student: Boolean = true
    var height: Double = 66.00
    val mobileApps: List<String> = listOf("Discord","Chrome","Youtube")
    println(name)
    println(cohort)
    println(student)
    println(height)
    println(mobileApps)

    println("My name is $name")

    println("My name is $name and I am currently enrolled in $currentCourse-$cohort.\nI live in $yourCountry")

    if(myAge >= 21){
        println("adult")
    } else {
        println("baby")
    }

    val grade = "A"
    when (grade){
        "A" -> println("excellent")
        "B" -> println("Good")
        "C" -> println("average")
        "D" -> println("bad")
        else -> println("Keep improving")
    }

    for (i in 1..5){
        println(i)
    }

    val numbers: MutableList<String> = mutableListOf()
    for(number in -1..10){
        numbers.add("$number")
        if(number>0) {
            println("$number is positive")
        }else if(number==0){
            println("$number is zero")
        }
        else{
            println("$number is negative")
        }
    }

    for(item in numbers){
        println(item)
    }


    var gpa: Double = 2.5
    if(gpa >= 2.0){
        println("Pass")
    }else {
        println("Fail")
    }

    when {
        gpa in 3.5..4.0 -> println("A")
        gpa in 3.0..3.49 -> println("B")
        gpa in 2.5..2.99 -> println("C")
        gpa in 2.0..2.49 -> println("D")
        else -> println("F")
    }



    // CHALLENGE 6
    println("What is the product price?")
    val productPrice = readLine()!!.toDouble()

    println("How many items? (int)")
    val numberOfItems = readLine()!!.toInt()

    val totalCost = productPrice * numberOfItems

    if (totalCost > 100) {
        println("Discount applied!")
    } else {
        println("No discount applied")
    }

    println("Product price: $productPrice")
    println("Quantity: $numberOfItems")
    println("Total cost: $totalCost")


}