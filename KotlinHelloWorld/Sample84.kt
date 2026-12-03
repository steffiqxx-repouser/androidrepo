fun main() {
    val number: Double? = 3.5
    val result: Float? = number?.let { (it * 6).toFloat() }
    println(result)
}
