import java.io.ByteArrayOutputStream
import java.io.PrintStream
class Sample4Test {
    fun testMainOutput() {
        val output = captureOutput {
            main()
        }

        assertEquals(
            "100\n2400\n3700\n3800\nnull\n26\n",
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
            val tests = Sample4Test()
            tests.testMainOutput()
            println("Sample4Test: 1 test passed")
        }
    }
}
