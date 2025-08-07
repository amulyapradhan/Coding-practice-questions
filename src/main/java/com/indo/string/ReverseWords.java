package com.indo.string;

public class ReverseWords {

	public static void main(String[] args) {
        String input = "Hello World This is Java";
        String reversedWordsOrder = reverseWordsOrderInString1(input);
        System.out.println("Original String: " + input);
        System.out.println("Reversed Words Order String: " + reversedWordsOrder);
    }

    private static String reverseWordsOrderInString(String input) {
        // Split the string into words
        String[] words = input.split("\\s+");
        
        // Create a StringBuilder to store the result
        StringBuilder result = new StringBuilder();
        
        // Append words in reverse order
        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]).append(" ");
        }
        
        // Remove the trailing space and return the result
        return result.toString().trim();
    }
    
    
    private static String reverseWordsOrderInString1(String input) {
        // Split the string into words
        String[] words = input.split("\\s+");

        // Use a simple string concatenation to reverse the order
        String result = "";

        // Append words in reverse order
        for (int i = words.length - 1; i >= 0; i--) {
            result += words[i];
            if (i > 0) {
                result += " ";
            }
        }

        return result;
    }
}

