package com.indo.string;

public class ReverseStringWithSpaces {

    public static String reverseStringWithSpaces(String str) {
        // Split the string into words based on spaces
        String[] words = str.split("\\s+");

        // Reverse each word in the array
        for (int i = 0; i < words.length; i++) {
            words[i] = reverseString(words[i]);
        }

        // Join the reversed words back into a string
        return String.join(" ", words);
    }

    public static String reverseString(String str) {
        // Convert the string to a character array
        char[] charArray = str.toCharArray();

        // Two pointers approach to reverse the string
        int left = 0;
        int right = charArray.length - 1;
        while (left < right) {
            // Skip spaces
            if (charArray[left] == ' ') {
                left++;
            } else if (charArray[right] == ' ') {
                right--;
            } else {
                // Swap characters
                char temp = charArray[left];
                charArray[left] = charArray[right];
                charArray[right] = temp;
                left++;
                right--;
            }
        }

        // Convert the character array back to a string
        return new String(charArray);
    }

    public static void main(String[] args) {
        String inputString = "Hello World";
        System.out.println("Input String:");
        System.out.println(inputString);

        // Reverse the string while preserving the position of spaces
        String reversedString = reverseStringWithSpaces(inputString);
        System.out.println("Reversed String with Spaces Preserved:");
        System.out.println(reversedString);
    }
}

