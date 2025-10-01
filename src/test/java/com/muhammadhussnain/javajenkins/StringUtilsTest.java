package com.muhammadhussnain.javajenkins;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for StringUtils class
 */
@DisplayName("String Utils Tests")
public class StringUtilsTest {
    
    private StringUtils stringUtils;
    
    @BeforeEach
    void setUp() {
        stringUtils = new StringUtils();
    }
    
    @Test
    @DisplayName("String reversal should work correctly")
    void testReverse() {
        assertEquals("olleH", stringUtils.reverse("Hello"));
        assertEquals("", stringUtils.reverse(""));
        assertEquals("a", stringUtils.reverse("a"));
        assertEquals("321", stringUtils.reverse("123"));
        assertNull(stringUtils.reverse(null));
    }
    
    @Test
    @DisplayName("Palindrome detection should work correctly")
    void testIsPalindrome() {
        assertTrue(stringUtils.isPalindrome("racecar"));
        assertTrue(stringUtils.isPalindrome("A man a plan a canal Panama"));
        assertTrue(stringUtils.isPalindrome("race a car"));
        assertTrue(stringUtils.isPalindrome(""));
        assertFalse(stringUtils.isPalindrome("hello"));
        assertFalse(stringUtils.isPalindrome("Jenkins"));
        assertFalse(stringUtils.isPalindrome(null));
    }
    
    @Test
    @DisplayName("Word count should work correctly")
    void testWordCount() {
        assertEquals(3, stringUtils.wordCount("Hello Jenkins World"));
        assertEquals(1, stringUtils.wordCount("Hello"));
        assertEquals(0, stringUtils.wordCount(""));
        assertEquals(0, stringUtils.wordCount("   "));
        assertEquals(0, stringUtils.wordCount(null));
        assertEquals(5, stringUtils.wordCount("One   Two    Three Four Five"));
    }
    
    @Test
    @DisplayName("Title case conversion should work correctly")
    void testToTitleCase() {
        assertEquals("Hello World", stringUtils.toTitleCase("hello world"));
        assertEquals("Jenkins Ci Cd", stringUtils.toTitleCase("jenkins ci cd"));
        assertEquals("", stringUtils.toTitleCase(""));
        assertEquals("A", stringUtils.toTitleCase("a"));
        assertNull(stringUtils.toTitleCase(null));
        assertEquals("Hello  World", stringUtils.toTitleCase("hello  world"));
    }
    
    @Test
    @DisplayName("Whitespace removal should work correctly")
    void testRemoveWhitespace() {
        assertEquals("HelloWorld", stringUtils.removeWhitespace("Hello World"));
        assertEquals("", stringUtils.removeWhitespace("   "));
        assertEquals("", stringUtils.removeWhitespace(""));
        assertEquals("JenkinsCI", stringUtils.removeWhitespace("Jenkins CI"));
        assertNull(stringUtils.removeWhitespace(null));
    }
    
    @Test
    @DisplayName("Numeric string detection should work correctly")
    void testIsNumeric() {
        assertTrue(stringUtils.isNumeric("123"));
        assertTrue(stringUtils.isNumeric("-123"));
        assertTrue(stringUtils.isNumeric("123.45"));
        assertTrue(stringUtils.isNumeric("-123.45"));
        assertFalse(stringUtils.isNumeric("abc"));
        assertFalse(stringUtils.isNumeric("12a3"));
        assertFalse(stringUtils.isNumeric(""));
        assertFalse(stringUtils.isNumeric(null));
        assertFalse(stringUtils.isNumeric("12.34.56"));
    }
    
    @Test
    @DisplayName("Character counting should work correctly")
    void testCountCharacter() {
        assertEquals(3, stringUtils.countCharacter("hello", 'l'));
        assertEquals(1, stringUtils.countCharacter("hello", 'h'));
        assertEquals(0, stringUtils.countCharacter("hello", 'x'));
        assertEquals(0, stringUtils.countCharacter("", 'a'));
        assertEquals(0, stringUtils.countCharacter(null, 'a'));
    }
    
    @Test
    @DisplayName("String truncation should work correctly")
    void testTruncate() {
        assertEquals("Hello...", stringUtils.truncate("Hello World", 8));
        assertEquals("Hello World", stringUtils.truncate("Hello World", 20));
        assertEquals("Hello World", stringUtils.truncate("Hello World", 11));
        assertEquals("...", stringUtils.truncate("Hello", 3));
        assertEquals("", stringUtils.truncate("", 5));
        assertNull(stringUtils.truncate(null, 5));
    }
}