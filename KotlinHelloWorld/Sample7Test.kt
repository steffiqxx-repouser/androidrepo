class Sample7Test {
    fun testParseIntReturnsTrimmedInteger() {
        assertEquals(38, parseInt("38"))
    }

    fun testParseIntReturnsTrimmedNumber() {
        assertEquals(42, parseInt("  42  "))
    }

    fun testParseIntRejectsBlankInput() {
        assertFailsWith<IllegalArgumentException> {
            parseInt("   ")
        }
    }

    fun testParseIntRejectsNonNumericInput() {
        assertFailsWith<NumberFormatException> {
            parseInt("abc")
        }
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val tests = Sample7Test()
            tests.testParseIntReturnsTrimmedInteger()
            tests.testParseIntReturnsTrimmedNumber()
            tests.testParseIntRejectsBlankInput()
            tests.testParseIntRejectsNonNumericInput()
            println("Sample7Test: 4 tests passed")
        }
    }
}
