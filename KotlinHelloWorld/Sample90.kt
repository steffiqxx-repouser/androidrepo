fun applyToEvenNumbers(
    numbers: MutableList<Int>,
    operation: (Int) -> Int
) {
    for (index in numbers.indices) {
        if (numbers[index] % 2 == 0) {
            numbers[index] = operation(numbers[index])
        }
    }
}

fun main() {
    val divideByTen: (Int) -> Int = { it / 10 }
    val numbers = mutableListOf(10, 21, 40, 33, 80, 47)

    applyToEvenNumbers(numbers, divideByTen)

    println(numbers)
}
