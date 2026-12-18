#!/usr/bin/env kotlin

class BankAccount(val accountID: String, var balance: Double) {


    constructor() : this("UNKNOWN", 0.0)

    init {
        println("Account $accountID created with balance: ${fmt(balance)}")
    }

    fun deposit(amount: Double) {
        balance += amount
        println("Deposited ${fmt(amount)} -> New balance: ${fmt(balance)}")
    }

    fun withdraw(amount: Double) {
        if (amount <= balance) {
            balance -= amount
            println("Withdrew ${fmt(amount)} -> New balance: ${fmt(balance)}")
        } else {
            println("Error: Insufficient balance to withdraw ${fmt(amount)}")
        }
    }

    private fun fmt(x: Double): String =
        if (x % 1 == 0.0) x.toLong().toString() else x.toString()
}

fun main() {
    val account = BankAccount("ACC-101", 1000.0)
    account.deposit(500.0)
    account.withdraw(400.0)
    account.withdraw(2000.0)

    val empty = BankAccount()   // uses the no-arg constructor
    println("Empty account balance: ${empty.balance}")
}