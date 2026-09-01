package com.kotlin.lib

// TODO - add exception handling
fun getNumber(data: String) {
    try {
        data.toInt()
        println("Valid number: $data")
    } catch (e: NumberFormatException) {
        println("Invalid number format: $data")

    }
}

fun main() {
    getNumber("12") // string with only digits
    getNumber("a1as")
}

