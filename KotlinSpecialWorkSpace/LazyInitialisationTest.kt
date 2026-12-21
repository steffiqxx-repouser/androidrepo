package lazyinitialisation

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

class LazyInitialisationTest {
    fun testLazyInitialisation() {
        val output = captureStandardOutput {
            checkHashMapLazyIntialisation()
        }

        check("Lazy initialisation before access: wasCreated=false" in output)
        check("Lazy initialisation map value: Lazy value 1" in output)
        check("Lazy initialisation after access: wasCreated=true" in output)
    }
}

fun main() {
    LazyInitialisationTest().testLazyInitialisation()
    println("LazyInitialisationTest passed")
}
