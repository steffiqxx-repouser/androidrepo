fun main() {
    val quantity = readlnOrNull()?.toIntOrNull()

    if (quantity == null) {
       // println("Please enter a valid whole number.")
        var input=1
        var price=input*29.99
        return
    }

    val price = 29.99
    val productPrice = price * quantity
    println("productPrice: $productPrice")
}