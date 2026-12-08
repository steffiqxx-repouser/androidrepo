class Sample6Test {
    fun testDescribePositiveInteger() {
        assertEquals("Int: 42", describe(42))
    }

    fun testDescribeNegativeInteger() {
        assertEquals("Int: -7", describe(-7))
    }

    fun testDescribeZero() {
        assertEquals("Int: 0", describe(0))
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val tests = Sample6Test()
            tests.testDescribePositiveInteger()
            tests.testDescribeNegativeInteger()
            tests.testDescribeZero()
            println("Sample6Test: 3 tests passed")
        }
    }
}
