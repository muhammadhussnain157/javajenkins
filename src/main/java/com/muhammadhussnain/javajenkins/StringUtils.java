package com.muhammadhussnain.javajenkins;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility class for string operations
 * Great for testing string manipulation in Jenkins builds
 */
public class StringUtils {
    
    /**
     * Reverses a string
     * @param input input string
     * @return reversed string
     */
    public String reverse(String input) {
        if (input == null) {
            return null;
        }
        return new StringBuilder(input).reverse().toString();
    }
    
    /**
     * Checks if a string is a palindrome
     * @param input input string
     * @return true if palindrome, false otherwise
     */
    public boolean isPalindrome(String input) {
        if (input == null) {
            return false;
        }
        String cleaned = input.toLowerCase().replaceAll("[^a-z0-9]", "");
        return cleaned.equals(reverse(cleaned));
    }
    
    /**
     * Counts words in a string
     * @param input input string
     * @return number of words
     */
    public int wordCount(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }
        return input.trim().split("\\s+").length;
    }
    
    /**
     * Capitalizes first letter of each word
     * @param input input string
     * @return title case string
     */
    public String toTitleCase(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        
        return Arrays.stream(input.split("\\s+"))
                .map(word -> word.isEmpty() ? word : 
                     Character.toUpperCase(word.charAt(0)) + word.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
    }
    
    /**
     * Removes all whitespace from a string
     * @param input input string
     * @return string without whitespace
     */
    public String removeWhitespace(String input) {
        if (input == null) {
            return null;
        }
        return input.replaceAll("\\s", "");
    }
    
    /**
     * Checks if string contains only digits
     * @param input input string
     * @return true if numeric, false otherwise
     */
    public boolean isNumeric(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        return input.matches("-?\\d+(\\.\\d+)?");
    }
    
    /**
     * Counts occurrences of a character in a string
     * @param input input string
     * @param ch character to count
     * @return number of occurrences
     */
    public long countCharacter(String input, char ch) {
        if (input == null) {
            return 0;
        }
        return input.chars().filter(c -> c == ch).count();
    }
    
    /**
     * Truncates string to specified length with ellipsis
     * @param input input string
     * @param maxLength maximum length
     * @return truncated string
     */
    public String truncate(String input, int maxLength) {
        if (input == null) {
            return null;
        }
        if (input.length() <= maxLength) {
            return input;
        }
        return input.substring(0, maxLength - 3) + "...";
    }
}