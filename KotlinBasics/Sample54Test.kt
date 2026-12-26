import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.PrintStream

class Sample54Test {
    fun printsProvidedCatName() {
        val originalIn = System.`in`
        val originalOut = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setIn(ByteArrayInputStream("Milo\n".toByteArray()))
            System.setOut(PrintStream(captured))
            Class.forName("Sample54Kt").getDeclaredMethod("main").invoke(null)
        } finally {
            System.setIn(originalIn)
            System.setOut(originalOut)
        }
        check(captured.toString().trim() == "Milo")
    }
}

fun main() {
    Sample54Test().printsProvidedCatName()
    println("Sample54Test: passed")
}
