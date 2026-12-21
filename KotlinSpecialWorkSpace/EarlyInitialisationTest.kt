package earlyinitialisation

import java.io.ByteArrayOutputStream
import java.io.PrintStream

private fun captureStandardOutput(block: () -> Unit): String {
    val output = ByteArrayOutputStream()
    val original = System.out
    System.setOut(PrintStream(output))
    try {
        block()
    } finally {
        System.setOut(original)
    }
    return output.toString(Charsets.UTF_8.name())
}

class EarlyInitialisationTest {
    fun testEarlyInitialisation() {
        val output = captureStandardOutput {
            checkHashMapearlyInitialisation()
        }

        check("Early initialisation: HashMap contains 5 entries." in output)
    }
}

fun main() {
    EarlyInitialisationTest().testEarlyInitialisation()
    println("EarlyInitialisationTest passed")
}
