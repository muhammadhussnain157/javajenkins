package com.muhammadhussnain.javajenkins;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Calculator class
 * Demonstrates comprehensive testing for Jenkins CI/CD
 */
@DisplayName("Calculator Tests")
public class CalculatorTest {
    
    private Calculator calculator;
    
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }
    
    @Test
    @DisplayName("Addition should work correctly")
    void testAdd() {
        assertEquals(8.0, calculator.add(5, 3), 0.001);
        assertEquals(0.0, calculator.add(-5, 5), 0.001);
        assertEquals(-8.0, calculator.add(-5, -3), 0.001);
        assertEquals(7.5, calculator.add(3.5, 4), 0.001);
    }
    
    @Test
    @DisplayName("Subtraction should work correctly")
    void testSubtract() {
        assertEquals(2.0, calculator.subtract(5, 3), 0.001);
        assertEquals(-10.0, calculator.subtract(-5, 5), 0.001);
        assertEquals(-2.0, calculator.subtract(-5, -3), 0.001);
        assertEquals(-0.5, calculator.subtract(3.5, 4), 0.001);
    }
    
    @Test
    @DisplayName("Multiplication should work correctly")
    void testMultiply() {
        assertEquals(15.0, calculator.multiply(5, 3), 0.001);
        assertEquals(-25.0, calculator.multiply(-5, 5), 0.001);
        assertEquals(15.0, calculator.multiply(-5, -3), 0.001);
        assertEquals(14.0, calculator.multiply(3.5, 4), 0.001);
    }
    
    @Test
    @DisplayName("Division should work correctly")
    void testDivide() {
        assertEquals(2.0, calculator.divide(6, 3), 0.001);
        assertEquals(-2.0, calculator.divide(-6, 3), 0.001);
        assertEquals(2.5, calculator.divide(5, 2), 0.001);
    }
    
    @Test
    @DisplayName("Division by zero should throw exception")
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(-5, 0));
    }
    
    @Test
    @DisplayName("Power calculation should work correctly")
    void testPower() {
        assertEquals(8.0, calculator.power(2, 3), 0.001);
        assertEquals(1.0, calculator.power(5, 0), 0.001);
        assertEquals(25.0, calculator.power(5, 2), 0.001);
        assertEquals(0.25, calculator.power(2, -2), 0.001);
    }
    
    @Test
    @DisplayName("Square root should work correctly")
    void testSqrt() {
        assertEquals(3.0, calculator.sqrt(9), 0.001);
        assertEquals(5.0, calculator.sqrt(25), 0.001);
        assertEquals(0.0, calculator.sqrt(0), 0.001);
        assertEquals(2.236, calculator.sqrt(5), 0.001);
    }
    
    @Test
    @DisplayName("Square root of negative number should throw exception")
    void testSqrtNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-1));
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-25));
    }
    
    @Test
    @DisplayName("Factorial should work correctly")
    void testFactorial() {
        assertEquals(1, calculator.factorial(0));
        assertEquals(1, calculator.factorial(1));
        assertEquals(2, calculator.factorial(2));
        assertEquals(6, calculator.factorial(3));
        assertEquals(24, calculator.factorial(4));
        assertEquals(120, calculator.factorial(5));
    }
    
    @Test
    @DisplayName("Factorial of negative number should throw exception")
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-5));
    }
    
    @Test
    @DisplayName("Prime number detection should work correctly")
    void testIsPrime() {
        assertFalse(calculator.isPrime(1));
        assertTrue(calculator.isPrime(2));
        assertTrue(calculator.isPrime(3));
        assertFalse(calculator.isPrime(4));
        assertTrue(calculator.isPrime(5));
        assertFalse(calculator.isPrime(6));
        assertTrue(calculator.isPrime(7));
        assertFalse(calculator.isPrime(8));
        assertFalse(calculator.isPrime(9));
        assertFalse(calculator.isPrime(10));
        assertTrue(calculator.isPrime(11));
        assertTrue(calculator.isPrime(13));
        assertTrue(calculator.isPrime(17));
        assertTrue(calculator.isPrime(19));
        assertFalse(calculator.isPrime(25));
        assertFalse(calculator.isPrime(100));
    }
}