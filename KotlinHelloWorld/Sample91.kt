fun doubleBalances(users: Map<String, Double>) {
    fun doubleBalance(number: Double): Double = number * 2

    users.forEach { (name, balance) ->
        println("$name's bank balance doubled is ${doubleBalance(balance)}")
    }
}

fun main() {
    val users = mapOf(
        "Alice" to 55.55,
        "Bob" to 250.5,
        "Charlie" to 75.57
    )

    doubleBalances(users)
}
