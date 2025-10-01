package com.muhammadhussnain.javajenkins;


public class Application {
    
    public static void main(String[] args) {
        System.out.println("=== Java Jenkins Integration Demo ===");
        
        // Demonstrate Calculator
        Calculator calc = new Calculator();
        System.out.println("Calculator Demo:");
        System.out.println("5 + 3 = " + calc.add(5, 3));
        System.out.println("10 - 4 = " + calc.subtract(10, 4));
        System.out.println("6 * 7 = " + calc.multiply(6, 7));
        System.out.println("15 / 3 = " + calc.divide(15, 3));
        System.out.println("2^8 = " + calc.power(2, 8));
        
        // Demonstrate StringUtils
        StringUtils stringUtils = new StringUtils();
        System.out.println("\nString Utils Demo:");
        System.out.println("Reverse 'Jenkins': " + stringUtils.reverse("Jenkins"));
        System.out.println("Is 'racecar' palindrome? " + stringUtils.isPalindrome("racecar"));
        System.out.println("Word count in 'Hello Jenkins World': " + 
                         stringUtils.wordCount("Hello Jenkins World"));
        System.out.println("Title case 'hello jenkins': " + stringUtils.toTitleCase("hello jenkins"));
        
        System.out.println("\n=== Demo Complete ===");
    }
}