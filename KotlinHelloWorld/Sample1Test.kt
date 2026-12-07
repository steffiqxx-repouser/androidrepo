class Sample1Test {
    fun testMultiplyReturnsTrueAboveTen() {
        assertTrue(multiply(1))
    }

    fun testMultiplyReturnsTrueForCalculatedValue() {
        assertTrue(multiply(10))
    }

    fun testCheckReturnsFalseForTen() {
        assertFalse(check())
    }
}

fun main() {
    val tests = Sample1Test()
    tests.testMultiplyReturnsTrueAboveTen()
    tests.testMultiplyReturnsTrueForCalculatedValue()
    tests.testCheckReturnsFalseForTen()
    println("Sample1Test: 3 tests passed")
}
