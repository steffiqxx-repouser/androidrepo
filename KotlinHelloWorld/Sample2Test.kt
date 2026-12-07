import java.io.ByteArrayOutputStream
import java.io.PrintStream
class Sample2Test {
    fun testMainOutput() {
        val output = captureOutput {
            main(emptyArray())
        }

        assertEquals("num    48       abcdef\nnum 120\n", output)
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
}

fun main() {
    val tests = Sample2Test()
    tests.testMainOutput()
    println("Sample2Test: 1 test passed")
}
