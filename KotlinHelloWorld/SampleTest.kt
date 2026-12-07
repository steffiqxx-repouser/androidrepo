class SampleTest {
    fun testAdd() {
        assertEquals(80, add(38, 42))
    }

    fun testSubtractReturnsPositiveDifference() {
        assertEquals(5, subtract(42, 37))
        assertEquals(5, subtract(37, 42))
    }

    fun testMultiply() {
        assertEquals(100, multiply(10, 10))
    }

    fun testDivide() {
        assertEquals(5, divide(10, 2))
    }

    fun testConcat() {
        assertEquals("abcdef", concat("abc", "def"))
    }

    fun testDivideByZeroThrows() {
        assertFailsWith<ArithmeticException> {
            divide(10, 0)
        }
    }
}

fun main() {
    val tests = SampleTest()
    tests.testAdd()
    tests.testSubtractReturnsPositiveDifference()
    tests.testMultiply()
    tests.testDivide()
    tests.testConcat()
    tests.testDivideByZeroThrows()
    println("SampleTest: 6 tests passed")
}
