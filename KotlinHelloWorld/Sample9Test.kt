import java.io.ByteArrayOutputStream
import java.io.PrintStream

class Sample9Test {
    fun testMainOutput() {
        val output = captureOutput {
            main(emptyArray())
        }

        assertEquals("37\n", output)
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
    val tests = Sample9Test()
    tests.testMainOutput()
    println("Sample9Test: 1 test passed")
}
