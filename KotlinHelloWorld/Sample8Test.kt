class Sample8Test {
    fun testAddPrintsSum() {
        val output = captureOutput {
            add(48, 35) {}
        }

        assertEquals("a+b=83\n", output)
    }

    fun testAddHandlesNegativeValues() {
        val output = captureOutput {
            add(-10, 4) {}
        }

        assertEquals("a+b=-6\n", output)
    }

    private fun captureOutput(block: () -> Unit): String {
        val original = System.out
        val buffer = java.io.ByteArrayOutputStream()
        try {
            System.setOut(java.io.PrintStream(buffer))
            block()
        } finally {
            System.setOut(original)
        }
        return buffer.toString(Charsets.UTF_8).replace("\r\n", "\n")
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val tests = Sample8Test()
            tests.testAddPrintsSum()
            tests.testAddHandlesNegativeValues()
            println("Sample8Test: 2 tests passed")
        }
    }
}
