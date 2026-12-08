import java.io.ByteArrayOutputStream
import java.io.PrintStream

class Sample10Test {
    fun testMainOutput() {
        val output = captureOutput {
            main()
        }

        assertEquals(
            "[A, B, C]\n[1, 2, 4]\nPhone: Samsung galaxy s24 ultra\n" +
                "Samsung galaxy s24 ultra\n",
            output
        )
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
            val tests = Sample10Test()
            tests.testMainOutput()
            println("Sample10Test: 1 test passed")
        }
    }
}
