fun main() {
    val numbers = setOf(5, 12, 34, 7, 89, 100, 42)

    val doubleDigitNumbers = numbers.filter { it in 10..99 }

    println("Double-digit subset: $doubleDigitNumbers")
    println("Sum: ${doubleDigitNumbers.sum()}")
}
