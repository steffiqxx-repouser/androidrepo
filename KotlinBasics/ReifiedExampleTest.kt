import java.io.ByteArrayOutputStream
import java.io.PrintStream

class ReifiedExampleTest {
    fun printTypeUsesRuntimeType() {
        val original = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setOut(PrintStream(captured))
            printType(42)
            printType("hi")
        } finally {
            System.setOut(original)
        }
        check(captured.toString().trim().lines() == listOf("Int", "String"))
    }
}

fun main() {
    ReifiedExampleTest().printTypeUsesRuntimeType()
    println("ReifiedExampleTest: passed")
}
