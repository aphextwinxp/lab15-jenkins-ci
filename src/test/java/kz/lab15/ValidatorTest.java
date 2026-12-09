package kz.lab15;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
class ValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = new Validator();
    }

    @Test
    @Tag("smoke")
    void validEmailIsAccepted() {
        assertTrue(validator.isValidEmail("user@example.com"));
    }

    @Test
    void invalidEmailsAreRejected() {
        assertFalse(validator.isValidEmail("user@"));
        assertFalse(validator.isValidEmail("user.example.com"));
        assertFalse(validator.isValidEmail(null));
    }

    @Test
    @Tag("smoke")
    void strongPasswordIsAccepted() {
        assertTrue(validator.isValidPassword("Password1"));
    }

    @Test
    void passwordOfMinimumLengthIsAccepted() {
        assertTrue(validator.isValidPassword("Passwor1"));
    }

    @Test
    void shortPasswordIsRejected() {
        assertFalse(validator.isValidPassword("Short1A"));
    }

    @Test
    void passwordWithoutUppercaseIsRejected() {
        assertFalse(validator.isValidPassword("password1"));
    }

    @Test
    void passwordWithoutDigitIsRejected() {
        assertFalse(validator.isValidPassword("Passwordx"));
    }

    @Test
    void nullPasswordIsRejected() {
        assertFalse(validator.isValidPassword(null));
    }

    @Test
    void ageBoundariesAreChecked() {
        assertTrue(validator.isValidAge(0));
        assertTrue(validator.isValidAge(150));
        assertFalse(validator.isValidAge(-1));
        assertFalse(validator.isValidAge(151));
    }
}