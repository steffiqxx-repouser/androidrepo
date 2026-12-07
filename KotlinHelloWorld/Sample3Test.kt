import java.io.ByteArrayOutputStream
import java.io.PrintStream
class Sample3Test {
    fun testAlarm57Rings() {
        val output = captureOutput {
            main(emptyArray())
        }
        assertEquals("viral 57 alarm is ringing\n", output)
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
    val tests = Sample3Test()
    tests.testAlarm57Rings()
    println("Sample3Test: 1 test passed")
}
