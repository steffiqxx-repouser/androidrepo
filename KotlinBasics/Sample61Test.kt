import java.io.ByteArrayOutputStream
import java.io.PrintStream

class Sample61Test {
    fun setOperationsAndPropertiesArePrinted() {
        val original = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setOut(PrintStream(captured))
            Class.forName("Sample61Kt").getDeclaredMethod("main").invoke(null)
        } finally {
            System.setOut(original)
        }
        val output = captured.toString()
        check("numbers: [3, 6, 4, 2, 7]" in output)
        check("numbers.contains(4): true" in output)
        check("numbers.contains(5): false" in output)
        check("false" in output)
    }
}

fun main() {
    Sample61Test().setOperationsAndPropertiesArePrinted()
    println("Sample61Test: passed")
}
