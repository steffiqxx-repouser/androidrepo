import java.io.ByteArrayOutputStream
import java.io.PrintStream

class MainfunctionCallWithVarAndValTest {
    fun mainPrintsCalculatedValues() {
        val original = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setOut(PrintStream(captured))
            Class.forName("MainfunctionCallWithVarAndValKt").getDeclaredMethod("main").invoke(null)
        } finally {
            System.setOut(original)
        }
        check(captured.toString().trim().lines() == listOf("6077.5", "102", "97"))
    }
}

fun main() {
    MainfunctionCallWithVarAndValTest().mainPrintsCalculatedValues()
    println("MainfunctionCallWithVarAndValTest: passed")
}
