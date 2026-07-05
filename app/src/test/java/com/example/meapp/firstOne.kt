package com.example.meapp

class firstOne {
    fun analyzeIntList(input: List<Int>){
        var oddCount = 0
        var evenCount = 0
        input.forEach { i -> if(i % 2 == 0) evenCount += 1 else oddCount += 1 }

        println("Min value: ${input.minOrNull()}")
        println("Max value: ${input.maxOrNull()}")
        println("Sum: ${input.sum()}")
        println("Even count: $evenCount")
        println("Odd count: $oddCount")
    }
    fun isYourPasswordSafeOrNot(input: String) {
        val specialChars = """!@#$%^&*()-_=+[{]};:'",<.>/?\|`~"""

        val isLongEnough = input.length >= 8
        val hasDigit = input.any { it in '0'..'9' }
        val hasUpper = input.any { it in 'A'..'Z' }
        val hasLower = input.any { it in 'a'..'z' }
        val hasSpecial = input.any { it in specialChars }

        var score = 0
        if (isLongEnough) score++
        if (hasDigit) score++
        if (hasUpper) score++
        if (hasLower) score++
        if (hasSpecial) score++

        when (score) {
            in 0..2 -> println("password ($input) safety: slaben'ko")
            3 ->       println("password ($input) safety: normalno")
            4 ->       println("password ($input) safety: horosho")
            5 ->       println("password ($input) safety: otlichno")
        }
    }
}

fun main(){
    val tester = firstOne()

    println("analysis of array of nums")
    val numbers = listOf(12, 5, 8, 23, 42, 7, 14)
    tester.analyzeIntList(numbers)

    println("\n password check")
    tester.isYourPasswordSafeOrNot("12312")
    tester.isYourPasswordSafeOrNot("dksdk123")
    tester.isYourPasswordSafeOrNot("dskls!jwemkej2026")
}