import java.io.ByteArrayOutputStream
import java.io.PrintStream

class EncapsulationExampleTest {
    fun accountOperationsUpdateBalance() {
        val account = BankAccount(1000.0)
        check(account.getBalance() == 1000.0)
        account.deposit(250.0)
        check(account.getBalance() == 1250.0)
        account.withdraw(175.0)
        check(account.getBalance() == 1075.0)
    }
}

fun main() {
    EncapsulationExampleTest().accountOperationsUpdateBalance()
    println("EncapsulationExampleTest: passed")
}
