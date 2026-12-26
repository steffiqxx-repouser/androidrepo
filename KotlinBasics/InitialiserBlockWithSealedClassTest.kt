class InitialiserBlockWithSealedClassTest {
    fun initBlockUsesSealedClassMessage() {
        check(InitialiserBlockWithSealedClass().output == "Message from the sealed class")
    }
}

fun main() {
    InitialiserBlockWithSealedClassTest().initBlockUsesSealedClassMessage()
    println("InitialiserBlockWithSealedClassTest: passed")
}
