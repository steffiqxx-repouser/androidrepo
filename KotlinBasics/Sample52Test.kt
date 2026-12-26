import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.PrintStream

class Sample52Test {
    fun validQuantityPrintsProductPrice() {
        val originalIn = System.`in`
        val originalOut = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setIn(ByteArrayInputStream("3\n".toByteArray()))
            System.setOut(PrintStream(captured))
            Class.forName("Sample52Kt").getDeclaredMethod("main").invoke(null)
        } finally {
            System.setIn(originalIn)
            System.setOut(originalOut)
        }
        check(captured.toString().trim() == "productPrice: 89.97")
    }
}

fun main() {
    Sample52Test().validQuantityPrintsProductPrice()
    println("Sample52Test: passed")
}
