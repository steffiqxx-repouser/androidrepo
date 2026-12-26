import java.io.ByteArrayOutputStream
import java.io.PrintStream

class Sample62Test {
    fun intersectionAndContainmentArePrinted() {
        val original = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setOut(PrintStream(captured))
            Class.forName("Sample62Kt").getDeclaredMethod("main").invoke(null)
        } finally {
            System.setOut(original)
        }
        val output = captured.toString()
        check("56" in output)
        check("83" in output)
        check("is 21 a prime number: true" in output)
    }
}

fun main() {
    Sample62Test().intersectionAndContainmentArePrinted()
    println("Sample62Test: passed")
}
