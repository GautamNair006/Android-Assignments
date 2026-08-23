package com.kotlin.lib

fun main() {
    val phoneNumbers = listOf("1234567890", "123", "", "8987654321")

    // 1. Filter valid phone numbers (10 digits)
    val validNumbers = phoneNumbers.filter { it.length == 10 }

    println("Valid phone numbers: $validNumbers")

    // 2. Print all phone numbers, invalid ones as NaN
    phoneNumbers.forEach { number ->
        if (number.length == 10) {
            println(number)
        } else {
            println("NaN")
        }
    }
}
