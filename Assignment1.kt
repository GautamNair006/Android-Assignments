package com.kotlin.lib

fun main() {

    val data = "Hi! How are you?"

    // 1. how many vowels in the string
    val vowels = "aeiouAEIOU"
    val vowelCount = data.count { it in vowels }
    println("Vowel Count: $vowelCount")

    // 2. how many spaces
    val spaceCount = data.count { it == ' ' }
    println("Number of spaces: $spaceCount")

    // use of 'when' as a expression
    val message = when {
        vowelCount > spaceCount -> "More vowels than spaces"
        spaceCount > vowelCount -> "More spaces than vowels"
        else -> "Equal number of vowels and spaces"
    }
    println(message)
}