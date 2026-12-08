import java.io.ByteArrayOutputStream
import java.io.PrintStream

class Sample5Test {
    fun testMainOutput() {
        val output = captureOutput {
            main()
        }

        assertEquals("You are at the same level\n", output)
    }

    private fun captureOutput(block: () -> Unit): String {
        val original = System.out
        val buffer = ByteArrayOutputStream()
        try {
            System.setOut(PrintStream(buffer))
            block()
        } finally {
            System.setOut(original)
        }
        return buffer.toString(Charsets.UTF_8).replace("\r\n", "\n")
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val tests = Sample5Test()
            tests.testMainOutput()
            println("Sample5Test: 1 test passed")
        }
    }
}
