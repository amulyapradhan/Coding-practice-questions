package com.indo.string;

public class Substrings {

    public static void printAllSubstrings(String str) {
        // Iterate through each character of the string
        for (int i = 0; i < str.length(); i++) {
            // Extract substrings starting from the current character
            for (int j = i + 1; j <= str.length(); j++) {
                System.out.println(str.substring(i, j));
            }
        }
    }

    public static void main(String[] args) {
        String inputString = "hello";
        System.out.println("Input String:");
        System.out.println(inputString);

        //Print all substrings of the string
        System.out.println("All Substrings:");
        printAllSubstrings(inputString);
        
    }
}

