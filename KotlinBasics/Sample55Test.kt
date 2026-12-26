import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.PrintStream

class Sample55Test {
    fun validNumberPrintsProduct() {
        val originalIn = System.`in`
        val originalOut = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setIn(ByteArrayInputStream("8\n".toByteArray()))
            System.setOut(PrintStream(captured))
            Class.forName("Sample55Kt").getDeclaredMethod("main").invoke(null)
        } finally {
            System.setIn(originalIn)
            System.setOut(originalOut)
        }
        check(captured.toString().trim() == "product5: 40")
    }
}

fun main() {
    Sample55Test().validNumberPrintsProduct()
    println("Sample55Test: passed")
}
