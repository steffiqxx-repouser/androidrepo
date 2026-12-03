fun main() {
    calculateCost("Laptop", 50000.0)

    val products = mapOf(
        "Keyboard" to 2500.0,
        "Mouse" to 1200.0
    )
    calculateCost(products)
}

fun calculateCost(productName: String, price: Double) {
    val totalCost = price * 1.20
    val formattedCost = "%.2f".format(totalCost)
    println("$productName costs $formattedCost including 20% tax.")
}

fun calculateCost(products: Map<String, Double>) {
    for ((productName, price) in products) {
        calculateCost(productName, price)
    }
}
