package kz.lab15;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
class BankAccountTest {

    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount("Kanat", 100.0);
    }

    @Test
    void constructorStoresOwnerAndBalance() {
        assertEquals("Kanat", account.getOwner());
        assertEquals(100.0, account.getBalance(), 1e-9);
    }

    @Test
    void constructorRejectsBlankOwner() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(" ", 10.0));
    }

    @Test
    void constructorRejectsNegativeBalance() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("Kanat", -1.0));
    }

    @Test
    @Tag("smoke")
    void depositIncreasesBalance() {
        account.deposit(50.0);
        assertEquals(150.0, account.getBalance(), 1e-9);
    }

    @Test
    void depositRejectsNonPositiveAmount() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
    }

    @Test
    @Tag("smoke")
    void withdrawDecreasesBalance() {
        account.withdraw(40.0);
        assertEquals(60.0, account.getBalance(), 1e-9);
    }

    @Test
    void withdrawAllowsExactBalance() {
        account.withdraw(100.0);
        assertEquals(0.0, account.getBalance(), 1e-9);
    }

    @Test
    void withdrawMoreThanBalanceThrows() {
        assertThrows(IllegalStateException.class, () -> account.withdraw(100.01));
    }

    @Test
    void withdrawRejectsNonPositiveAmount() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-5));
    }

    @Test
    @Tag("smoke")
    void transferMovesMoneyBetweenAccounts() {
        BankAccount other = new BankAccount("Aigerim", 10.0);
        account.transfer(other, 30.0);
        assertEquals(70.0, account.getBalance(), 1e-9);
        assertEquals(40.0, other.getBalance(), 1e-9);
    }

    @Test
    void transferToNullThrows() {
        assertThrows(IllegalArgumentException.class, () -> account.transfer(null, 10.0));
    }
}