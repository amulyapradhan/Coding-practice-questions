package com.indo.string;

public class CharacterPercentage {

    public static void findCharacterPercentage(String str) {
        // Initialize counters for each category
        int uppercaseCount = 0;
        int lowercaseCount = 0;
        int digitCount = 0;
        int specialCharCount = 0;

        // Iterate through each character of the string
        for (char ch : str.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                uppercaseCount++;
            } else if (Character.isLowerCase(ch)) {
                lowercaseCount++;
            } else if (Character.isDigit(ch)) {
                digitCount++;
            } else {
                specialCharCount++;
            }
        }

        // Calculate total characters in the string
        int totalChars = str.length();

        // Calculate percentages
        double uppercasePercentage = (double) uppercaseCount / totalChars * 100;
        double lowercasePercentage = (double) lowercaseCount / totalChars * 100;
        double digitPercentage = (double) digitCount / totalChars * 100;
        double specialCharPercentage = (double) specialCharCount / totalChars * 100;

        // Print percentages
        System.out.println("Percentage of Uppercase Letters: " + uppercasePercentage + "%");
        System.out.println("Percentage of Lowercase Letters: " + lowercasePercentage + "%");
        System.out.println("Percentage of Digits: " + digitPercentage + "%");
        System.out.println("Percentage of Special Characters: " + specialCharPercentage + "%");
    }

    public static void main(String[] args) {
        String inputString = "Hello World! 123";
        System.out.println("Input String:");
        System.out.println(inputString);

        // Find percentages of characters in the string
        findCharacterPercentage(inputString);
    }
}

