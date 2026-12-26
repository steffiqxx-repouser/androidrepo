import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.PrintStream

class Sample53Test {
    fun validNumberPrintsCalculatedResult() {
        val originalIn = System.`in`
        val originalOut = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setIn(ByteArrayInputStream("10\n".toByteArray()))
            System.setOut(PrintStream(captured))
            Class.forName("Sample53Kt").getDeclaredMethod("main").invoke(null)
        } finally {
            System.setIn(originalIn)
            System.setOut(originalOut)
        }
        check(captured.toString().trim() == "Result after 5% increase: 70.0")
    }
}

fun main() {
    Sample53Test().validNumberPrintsCalculatedResult()
    println("Sample53Test: passed")
}
