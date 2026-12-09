package kz.lab15;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
class BankAccountIT {

    @Test
    void chainOfTransfersKeepsTotalAmount() {
        BankAccount a = new BankAccount("A", 1000.0);
        BankAccount b = new BankAccount("B", 200.0);
        BankAccount c = new BankAccount("C", 0.0);

        a.transfer(b, 300.0);
        b.transfer(c, 100.0);

        assertEquals(700.0, a.getBalance(), 1e-9);
        assertEquals(400.0, b.getBalance(), 1e-9);
        assertEquals(100.0, c.getBalance(), 1e-9);
        assertEquals(1200.0, a.getBalance() + b.getBalance() + c.getBalance(), 1e-9);
    }

    @Test
    void failedTransferDoesNotChangeBalances() {
        BankAccount a = new BankAccount("A", 100.0);
        BankAccount b = new BankAccount("B", 50.0);

        assertThrows(IllegalStateException.class, () -> a.transfer(b, 5000.0));

        assertEquals(100.0, a.getBalance(), 1e-9);
        assertEquals(50.0, b.getBalance(), 1e-9);
    }
}