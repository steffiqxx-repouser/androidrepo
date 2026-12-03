fun main() {
    val products = mapOf(
        "Laptop" to 999.99,
        "Headphones" to 79.99,
        "Keyboard" to 49.99
    )

    for ((product, price) in products) {
        println("$product: ${"%.2f".format(addTax(price))}")
    }
}

fun addTax(price: Double): Double {
    return price * 1.20
}
