package com.indo.string;

public class RemoveWhiteSpace {

	public static String removeWhiteSpace(String str) {
        // Remove all whitespace characters using regular expression
        return str.replaceAll("\\s+", "");
    }

    public static void main(String[] args) {
        String inputString = "   Hello,   World!   ";
        System.out.println("Input String:");
        System.out.println(inputString);

        // Remove whitespace characters from the string
        String stringWithoutWhiteSpace = removeWhiteSpace(inputString);
        System.out.println("String without white spaces:");
        System.out.println(stringWithoutWhiteSpace);
    }

}
