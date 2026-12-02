fun main() {
    print("Enter your name: ")
    val name = readlnOrNull()?.trim().orEmpty()

    if (name.isEmpty()) {
        println("Please enter your name.")
    } else {
        val greeting = when (name.first().uppercaseChar()) {
            'A', 'B', 'C' -> "Hello"
            'D', 'E', 'F' -> "Hi"
            else -> "Welcome"
        }

        println("$greeting, $name!")
    }
}