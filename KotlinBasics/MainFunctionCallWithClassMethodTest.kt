class MainFunctionCallWithClassMethodTest {
    fun calculatorAddsValues() {
        check(Calculator(55, 75).add() == 130)
    }
}

fun main() {
    MainFunctionCallWithClassMethodTest().calculatorAddsValues()
    println("MainFunctionCallWithClassMethodTest: passed")
}
