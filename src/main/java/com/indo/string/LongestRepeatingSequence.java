package com.indo.string;

import java.util.HashMap;

public class LongestRepeatingSequence {

    public static String findLongestRepeatingSequence(String str) {
        int maxLength = 0; // Length of the longest repeating sequence found so far
        String longestSequence = ""; // Longest repeating sequence found so far

        // Iterate through each character of the string
        for (int i = 0; i < str.length(); i++) {
            // Iterate through each subsequent character to find repeating sequences
            for (int j = i + 1; j < str.length(); j++) {
                // Extract substring starting from current character and compare with subsequent substrings
                String substring = str.substring(i, j);
                int length = substring.length();
                if (j + length <= str.length() && str.substring(j, j + length).equals(substring)) {
                    // If repeating sequence found, update maxLength and longestSequence
                    if (length > maxLength) {
                        maxLength = length;
                        longestSequence = substring;
                    }
                }
            }
        }

        return longestSequence;
    }

    private static String findLongestSubstring(String s) {
        HashMap<Character, Integer> charIndexMap = new HashMap<>();
        int start = 0, maxLength = 0, startOfLongest = 0;

        for (int end = 0; end < s.length(); end++) {
            char currentChar = s.charAt(end);

            // If the character is already in the map, update the start position
            if (charIndexMap.containsKey(currentChar) && charIndexMap.get(currentChar) >= start) {
                start = charIndexMap.get(currentChar) + 1;
            }

            // Update the character's latest index
            charIndexMap.put(currentChar, end);

            // Update the longest substring details
            if (end - start + 1 > maxLength) {
                maxLength = end - start + 1;
                startOfLongest = start;
            }
        }

        // Return the longest substring
        return s.substring(startOfLongest, startOfLongest + maxLength);
    }
    
    
    public static void main(String[] args) {
        String inputString = "abcdefabcdefabc";
        System.out.println("Input String:");
        System.out.println(inputString);

        // Find the longest repeating sequence in the string
        String longestSequence = findLongestRepeatingSequence(inputString);
        System.out.println(findLongestSubstring(inputString));
        if (!longestSequence.isEmpty()) {
            System.out.println("Longest Repeating Sequence: " + longestSequence);
        } else {
            System.out.println("No repeating sequence found.");
        }
    }
}

