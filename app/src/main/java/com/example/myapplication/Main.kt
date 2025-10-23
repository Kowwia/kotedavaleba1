open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposited $$amount to account $accountNumber. Current balance: $$balance")
        } else {
            println("Deposit failed, amount must be positive.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrew $$amount from account $accountNumber. Remaining balance: $$balance")
        } else {
            println("Withdrawal failed. Insufficient funds/invalid amount.")
        }
    }

    fun printInfo() {
        println("Account Info → Number: $accountNumber, Owner: $ownerName, Balance: $$balance")
    }
}

class SavingsAccount(accountNumber: String, ownerName: String) :
    Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Transaction limit exceeded! Max: $500 per transaction.")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(accountNumber: String, ownerName: String, val transactionFee: Double = 2.0) :
    Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
            println("A transaction fee of $$transactionFee was applied.")
        } else {
            println("Withdrawal failed. Insufficient funds (including transaction fee.)")
        }
    }
}

// 3
fun main() {
    val savings = SavingsAccount("S101", "George G.")
    val vip = VIPAccount("V202", "Mariam A.")

    savings.deposit(1000.0)
    vip.deposit(1000.0)

    println("\n  >>>>>>>>>>> Savings Account Withdrawal Test")
    savings.withdraw(600.0)
    savings.withdraw(400.0)

    println("\n  >>>>>>>>>>>  VIP Account Withdrawal Test")
    vip.withdraw(200.0)

    println("\n  >>>>>>>>>>>  Final Account Info")
    savings.printInfo()
    vip.printInfo()
}
