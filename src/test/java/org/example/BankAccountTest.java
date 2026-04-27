package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void testDepositBerhasil() {
        BankAccount acc = new BankAccount(1000);
        acc.deposit(500);
        assertEquals(1500, acc.getBalance());
    }

    // TAMBAHKAN INI: Test Withdraw Berhasil
    @Test
    void testWithdrawBerhasil() {
        BankAccount acc = new BankAccount(1000);
        acc.withdraw(400);
        assertEquals(600, acc.getBalance());
    }

    // TAMBAHKAN INI: Test Withdraw Gagal (Saldo tidak cukup)
    @Test
    void testWithdrawGagal() {
        BankAccount acc = new BankAccount(100);
        // Ini akan memastikan program mengeluarkan error jika tarik saldo > saldo ada
        assertThrows(ArithmeticException.class, () -> {
            acc.withdraw(500);
        });
    }
}