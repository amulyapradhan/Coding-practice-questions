package com.indo.string;

import java.util.HashMap;
import java.util.Map;

public class CountEachCharacterOccurrences {

	public static void countEachCharacterOccurrences(String str) {
        // Create a HashMap to store character counts
        Map<Character, Integer> charCountMap = new HashMap<>();

        // Iterate through each character in the string and update its count in the map
        for (char ch : str.toCharArray()) {
            charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
        }

        // Print character occurrences
        System.out.println("Character occurrences in the string:");
        for (char ch : charCountMap.keySet()) {
            System.out.println("'" + ch + "': " + charCountMap.get(ch));
        }
    }

	public static void countEachCharacterOccurrence(String str) {
        // Assuming ASCII characters (0-127), create an array to store character counts
        int[] charCountArray = new int[128];

        // Iterate through each character in the string and update its count in the array
        for (char ch : str.toCharArray()) {
            charCountArray[ch]++;
        }

        // Print character occurrences
        System.out.println("Character occurrences in the string:");
        for (int i = 0; i < 128; i++) {
            if (charCountArray[i] > 0) {
                System.out.println("'" + (char) i + "': " + charCountArray[i]);
            }
        }
    }
	
    public static void main(String[] args) {
        String inputString = "Hello, World!";
        System.out.println("Input String:");
        System.out.println(inputString);

        // Count and print occurrences of each character in the string
        countEachCharacterOccurrences(inputString);
        countEachCharacterOccurrence(inputString);
    }
}
