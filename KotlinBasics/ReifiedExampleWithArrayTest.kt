import java.io.ByteArrayOutputStream
import java.io.PrintStream

class ReifiedExampleWithArrayTest {
    fun printTypeUsesArrayElementType() {
        val original = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setOut(PrintStream(captured))
            printType(arrayOf(42, 37))
            printType(arrayOf("hi"))
        } finally {
            System.setOut(original)
        }
        check(captured.toString().trim().lines().take(2) == listOf("Int", "String"))
    }
}

fun main() {
    ReifiedExampleWithArrayTest().printTypeUsesArrayElementType()
    println("ReifiedExampleWithArrayTest: passed")
}
