class FunctionOverloadingByTypeTest {
    fun overloadsReturnTypeSpecificDescriptions() {
        check(describe(42) == "Int: 42")
        check(describe("Alex") == "Text: Alex")
        check(describe(3.14) == "Dec: 3.14")
    }
}

fun main() {
    FunctionOverloadingByTypeTest().overloadsReturnTypeSpecificDescriptions()
    println("FunctionOverloadingByTypeTest: passed")
}
