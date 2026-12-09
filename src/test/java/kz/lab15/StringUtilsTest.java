package kz.lab15;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
class StringUtilsTest {

    private StringUtils utils;

    @BeforeEach
    void setUp() {
        utils = new StringUtils();
    }

    @Test
    @Tag("smoke")
    void reverseReversesText() {
        assertEquals("cba", utils.reverse("abc"));
    }

    @Test
    void reverseOfNullIsNull() {
        assertNull(utils.reverse(null));
    }

    @Test
    @Tag("smoke")
    void palindromeIgnoresCaseAndPunctuation() {
        assertTrue(utils.isPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    void nonPalindromeIsRejected() {
        assertFalse(utils.isPalindrome("hello"));
    }

    @Test
    void nullIsNotPalindrome() {
        assertFalse(utils.isPalindrome(null));
    }

    @Test
    void countVowelsCountsAllVowels() {
        assertEquals(5, utils.countVowels("Education"));
    }

    @Test
    void countVowelsHandlesNullAndNoVowels() {
        assertEquals(0, utils.countVowels(null));
        assertEquals(0, utils.countVowels("rhythm"));
    }

    @Test
    void capitalizeUppercasesFirstLetter() {
        assertEquals("Kanat", utils.capitalize("kanat"));
    }

    @Test
    void capitalizeKeepsEmptyAndNull() {
        assertEquals("", utils.capitalize(""));
        assertNull(utils.capitalize(null));
    }

    @Test
    void isBlankDetectsBlankValues() {
        assertTrue(utils.isBlank(null));
        assertTrue(utils.isBlank("   "));
        assertFalse(utils.isBlank("a"));
    }
}