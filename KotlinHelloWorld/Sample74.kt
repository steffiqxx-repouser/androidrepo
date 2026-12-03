fun main() {
    println("Enter a number:")
    val maxValue = readlnOrNull()?.toIntOrNull()

    if (maxValue == null) {
        println("Invalid input. Please enter a valid number.")
    } else {
        for (number in (maxValue - 1) downTo 1) {
            if (number % 7 == 0) {
                println(number)
            }
        }
    }
}