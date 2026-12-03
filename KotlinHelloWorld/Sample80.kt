fun main() {
    printMessageSize("Hello")
    printMessageSize(5)
}

fun printMessageSize(message: String) {
    println(message.length)
}

fun printMessageSize(size: Int) {
    println("*".repeat(size.coerceAtLeast(0)))
}
