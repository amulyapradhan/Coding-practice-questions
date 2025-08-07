package com.indo.string;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class PrintDuplicateWords {

	public static void printDuplicateWords(String str) {
        // Split the string into words
        String[] words = str.split("\\s+");

        // Create a HashMap to store word counts
        Map<String, Integer> wordCountMap = new HashMap<>();

        // Count occurrences of each word
        for (String word : words) {
            wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
        }

        // Print duplicate words
        System.out.println("Duplicate words in the string:");
//        for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
//            if (entry.getValue() > 1) {
//                System.out.println(entry.getKey());
//            }
//        }
        
        for (String word : wordCountMap.keySet()) {
            if (wordCountMap.get(word) > 1) {
                System.out.println(word);
            }
        }
    }

	public static void printDuplicateWord(String str) {
        // Split the string into words
        String[] words = str.split("\\s+");

        // Create a Set to store unique words
        Set<String> uniqueWords = new HashSet<>();
        // Create a Set to store duplicate words
        Set<String> duplicateWords = new HashSet<>();

        // Iterate through words and identify duplicates
        for (String word : words) {
            if (!uniqueWords.add(word)) {
                duplicateWords.add(word);
            }
        }

        // Print duplicate words
        System.out.println("Duplicate words in the string:");
        for (String word : duplicateWords) {
            System.out.println(word);
        }
    }
	
	
	public static void printDuplicateWords1(String str) {
        // Split the string into words
        String[] words = str.split("\\s+");

        // Iterate through each word and compare with subsequent words
        System.out.println("Duplicate words in the string:");
        for (int i = 0; i < words.length; i++) {
            // Skip if the word is already checked
            if (words[i] == null) {
                continue;
            }
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    System.out.println(words[i]);
                    // Mark the duplicate word as checked
                    words[j] = null;
                }
            }
        }
    }
	
	
    public static void main(String[] args) {
        String inputString = "Java is great and Java is powerful";
        System.out.println("Input String:");
        System.out.println(inputString);

        // Print duplicate words in the string
        printDuplicateWords(inputString);
    }

}
