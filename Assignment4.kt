package com.kotlin.lib

// bankaccount
open class BankAccount(
    val accName: String,
    val accNumber: Int
) {
    var balance: Int = 0

    open fun displayInfo() {
        println("Account Holder: $accName")
        println("Account Number: $accNumber")
        println("Balance: $balance")
    }
}

// savingaccount
class SavingAccount(
    accName: String,
    accNumber: Int,
    val interestRate: Float
) : BankAccount(accName, accNumber) {

    fun credit(amount: Int) {
        balance += amount
        println("Credited $amount. New Balance: $balance")
    }

    fun debit(amount: Int) {
        if (amount <= balance) {
            balance -= amount
            println("Debited $amount. New Balance: $balance")
        } else {
            println("Insufficient balance!")
        }
    }

    override fun displayInfo() {
        super.displayInfo()
        println("Interest Rate: $interestRate%")
    }
}

fun main() {
    val savings = SavingAccount("name", 12345, 4.5f)

    savings.displayInfo()
    savings.credit(1000)
    savings.debit(300)
    savings.displayInfo()
}
