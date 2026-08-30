package com.kotlin.lib

// TODO - add exception handling
fun getNumber(data: String): Int {
    return try {
        data.toInt()
    } catch (e: NumberFormatException) {
        println("Invalid number format: $data")
        0
    }
}

fun main() {
    getNumber("12") // string with only digits
    getNumber("a1as")
}

