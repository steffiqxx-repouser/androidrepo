class Math{
    fun add(a: Int, b: Int): Int {
        return a + b
    }
    fun subtract(a: Int, b: Int): Int {
        return a - b
    }
    fun multiply(a: Int, b: Int): Int {
        return a * b
    }
    fun divide(a: Int, b: Int): Int {
        return a / b
    }
}

fun main() {
    val math = Math()
    println("Addition: ${math.add(55, 5)}")
    println("Subtraction: ${math.subtract(55, 5)}")
    println("Multiplication: ${math.multiply(55, 5)}")
    println("Division: ${math.divide(75, 5)}")
}