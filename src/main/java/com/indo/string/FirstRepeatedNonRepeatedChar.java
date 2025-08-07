package com.indo.string;
import java.util.HashMap;
import java.util.Map;

public class FirstRepeatedNonRepeatedChar {

    public static char findFirstRepeatedChar(String str) {
        // Create a HashMap to store character counts
        Map<Character, Integer> charCountMap = new HashMap<>();

        // Iterate through each character of the string
        for (char ch : str.toCharArray()) {
            // Increment count of character in the map
            charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);

            // If count becomes 2, return the character (first repeated character)
            if (charCountMap.get(ch) == 2) {
                return ch;
            }
        }

        // If no repeated character found, return '\0'
        return '\0';
    }

    public static char findFirstNonRepeatedChar(String str) {
        // Create a HashMap to store character counts
        Map<Character, Integer> charCountMap = new HashMap<>();

        // Iterate through each character of the string and count occurrences
        for (char ch : str.toCharArray()) {
            charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
        }

        // Iterate through the string again to find the first non-repeated character
        for (char ch : str.toCharArray()) {
            // If count is 1, return the character (first non-repeated character)
            if (charCountMap.get(ch) == 1) {
                return ch;
            }
        }

        // If no non-repeated character found, return '\0'
        return '\0';
    }

    public static void main(String[] args) {
        String inputString = "hello world";
        System.out.println("Input String:");
        System.out.println(inputString);

        // Find the first repeated character in the string
        char firstRepeatedChar = findFirstRepeatedChar(inputString);
        if (firstRepeatedChar != '\0') {
            System.out.println("First Repeated Character: " + firstRepeatedChar);
        } else {
            System.out.println("No repeated characters found.");
        }

        // Find the first non-repeated character in the string
        char firstNonRepeatedChar = findFirstNonRepeatedChar(inputString);
        if (firstNonRepeatedChar != '\0') {
            System.out.println("First Non-Repeated Character: " + firstNonRepeatedChar);
        } else {
            System.out.println("No non-repeated characters found.");
        }
    }
}

