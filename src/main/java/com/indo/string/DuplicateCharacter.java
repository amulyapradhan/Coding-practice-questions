package com.indo.string;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class DuplicateCharacter {
	public static void printDuplicateCharacters(String str) {
        // Create a HashMap to store character counts
        HashMap<Character, Integer> charCountMap = new HashMap<>();

        // Convert the string to an array of characters
        char[] characters = str.toCharArray();

        // Iterate through each character and update character counts in the HashMap
        for (char ch : characters) {
            charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
        }

        // Print duplicate characters
        System.out.println("Duplicate characters in the string:");
        for (char ch : charCountMap.keySet()) {
            if (charCountMap.get(ch) > 1) {
                System.out.println(ch);
            }
        }
    }

	
	// using set 	
	public static void printDuplicateCharacters1(String str) {
        // Create a Set to store seen characters
        Set<Character> seenCharacters = new HashSet<>();
        // Create a Set to store duplicate characters
        Set<Character> duplicateCharacters = new HashSet<>();

        // Iterate through each character in the string
        for (char ch : str.toCharArray()) {
            if (!seenCharacters.add(ch)) {
                // If the character is already in the seenCharacters set, it's a duplicate
                duplicateCharacters.add(ch);
            }
        }

        // Print duplicate characters
        System.out.println("Duplicate characters in the string:");
        for (char ch : duplicateCharacters) {
            System.out.println(ch);
        }
    }
	
    public static void main(String[] args) {
        String inputString = "programming";
        System.out.println("Input String:");
        System.out.println(inputString);

        // Print duplicate characters in the string
        printDuplicateCharacters(inputString);
    }
}
