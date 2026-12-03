fun main() {
    while (true) {
        println("Enter a number:")
        val input = readlnOrNull()?.toIntOrNull()

        if (input == null || input < 0) {
            println("Invalid input. Please enter a valid number.")
            continue
        }

        var factorial: Long = 1
        var reachedLimit = false

        for (number in 1..input) {
            if (factorial > 3_000_000L / number) {
                reachedLimit = true
                break
            }
            factorial *= number.toLong()
        }

        if (reachedLimit) {
            break
        }

        println("The factorial of $input is $factorial.")
    }
}
