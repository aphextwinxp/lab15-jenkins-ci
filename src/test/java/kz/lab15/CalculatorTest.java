package kz.lab15;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@Tag("regression")
class CalculatorTest {

    private Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    @Test
    @Tag("smoke")
    void addReturnsSum() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void subtractReturnsDifference() {
        assertEquals(2, calc.subtract(5, 3));
    }

    @Test
    void multiplyReturnsProduct() {
        assertEquals(12, calc.multiply(4, 3));
    }

    @Test
    @Tag("smoke")
    void divideReturnsFraction() {
        assertEquals(3.5, calc.divide(7, 2), 1e-9);
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(ArithmeticException.class, () -> calc.divide(1, 0));
    }

    @Test
    void factorialOfFiveIs120() {
        assertEquals(120L, calc.factorial(5));
    }

    @Test
    void factorialOfZeroIsOne() {
        assertEquals(1L, calc.factorial(0));
    }

    @Test
    void factorialOfNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.factorial(-1));
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 3, 7, 97})
    void primesAreDetected(int n) {
        assertTrue(calc.isPrime(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {-5, 0, 1, 4, 9, 25, 100})
    void nonPrimesAreDetected(int n) {
        assertFalse(calc.isPrime(n));
    }
}