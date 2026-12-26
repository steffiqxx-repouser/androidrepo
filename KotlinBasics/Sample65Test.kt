import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.PrintStream

class Sample65Test {
    fun leapYearHasFebruary29() {
        val originalIn = System.`in`
        val originalOut = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setIn(ByteArrayInputStream("2024\n".toByteArray()))
            System.setOut(PrintStream(captured))
            Class.forName("Sample65Kt").getDeclaredMethod("main").invoke(null)
        } finally {
            System.setIn(originalIn)
            System.setOut(originalOut)
        }
        val output = captured.toString()
        check("February has 29 days" in output)
        check("December has 31 days" in output)
    }
}

fun main() {
    Sample65Test().leapYearHasFebruary29()
    println("Sample65Test: passed")
}
