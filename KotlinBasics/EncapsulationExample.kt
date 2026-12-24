class BankAccount(initialBalance: Double) {
    private var balance = initialBalance

    fun getBalance(): Double = balance

    fun deposit(amount: Double) {
        require(amount > 0) { "Deposit amount must be positive." }
        balance += amount
    }

    fun withdraw(amount: Double) {
        require(amount > 0) { "Withdrawal amount must be positive." }
        require(amount <= balance) { "Insufficient balance." }
        balance -= amount
    }
}

fun main() {
    val account = BankAccount(initialBalance = 1000.0)

    println("Initial balance: ${account.getBalance()}")
    account.deposit(250.0)
    println("Balance after deposit: ${account.getBalance()}")
    account.withdraw(175.0)
    println("Balance after withdrawal: ${account.getBalance()}")
}
