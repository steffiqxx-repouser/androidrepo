fun main() {
    while (true) {
        println("Enter a number:")
        val input = readlnOrNull()?.toIntOrNull()

        if (input == null) {
            println("Invalid input. Please enter a valid number.")
        } else if (input > 100) {
            break
        }
    }
}