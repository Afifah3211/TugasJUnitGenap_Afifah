package org.example;

public class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Harus lebih dari 0");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > balance) throw new ArithmeticException("Saldo tidak cukup!");
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}