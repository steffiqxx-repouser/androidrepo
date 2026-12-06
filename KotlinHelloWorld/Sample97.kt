class Calculator{
    var total: Int = 0
    fun add(a: Int): Int {
        total = a + total
        return total
    }
    fun subtract(a: Int): Int {
        total = total - a
        return total
    }
    fun multiply(a: Int): Int {
        total = a * total
        return total
    }
    fun divide(a: Int): Int {
        total = total / a
        return total
    
    }
    fun reset() {
        total = 0
    }
    
}
fun main() {
    val calculator = Calculator()
    println("Addition: ${calculator.add(75)}")
    println("Subtraction: ${calculator.subtract(55)}")
    println("Multiplication: ${calculator.multiply(53)}")
    println("Division: ${calculator.divide(27)}")
}