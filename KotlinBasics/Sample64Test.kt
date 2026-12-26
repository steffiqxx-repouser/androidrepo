import java.io.ByteArrayOutputStream
import java.io.PrintStream

class Sample64Test {
    fun retainAllIsAppliedAfterEachColorSetChange() {
        val original = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setOut(PrintStream(captured))
            Class.forName("Sample64Kt").getDeclaredMethod("main").invoke(null)
        } finally {
            System.setOut(original)
        }
        val output = captured.toString()
        check("acceptedColors: [black, red]" in output)
        check(output.trim().endsWith("acceptedColors: [black, red]"))
    }
}

fun main() {
    Sample64Test().retainAllIsAppliedAfterEachColorSetChange()
    println("Sample64Test: passed")
}
