import java.io.ByteArrayOutputStream
import java.io.PrintStream

class ReadOnlyListTest {
    fun mainPrintsBuiltList() {
        val original = System.out
        val captured = ByteArrayOutputStream()
        try {
            System.setOut(PrintStream(captured))
            Class.forName("ReadOnlyListKt").getDeclaredMethod("main").invoke(null)
        } finally {
            System.setOut(original)
        }
        check(captured.toString().trim() == "[abc, xyz]")
    }
}

fun main() {
    ReadOnlyListTest().mainPrintsBuiltList()
    println("ReadOnlyListTest: passed")
}
