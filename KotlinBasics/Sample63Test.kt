import java.io.ByteArrayOutputStream
import java.io.PrintStream

class Sample63Test {
    fun retainAllChangesFirstSet() {
        val original = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setOut(PrintStream(captured))
            Class.forName("Sample63Kt").getDeclaredMethod("main").invoke(null)
        } finally {
            System.setOut(original)
        }
        val output = captured.toString()
        check("drinks1:" in output && "ghi" in output && "abc" in output && "def" in output)
        check(output.endsWith("drinks1: []\n") || output.trim().endsWith("drinks1: []"))
    }
}

fun main() {
    Sample63Test().retainAllChangesFirstSet()
    println("Sample63Test: passed")
}
