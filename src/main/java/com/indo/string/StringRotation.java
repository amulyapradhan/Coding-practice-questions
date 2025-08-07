package com.indo.string;

public class StringRotation {

	public static boolean isRotation(String str1, String str2) {
        // Check if both strings are of the same length and not empty
        if (str1.length() != str2.length() || str1.isEmpty() || str2.isEmpty()) {
            return false;
        }

        // Concatenate str1 with itself
        String concatenatedStr = str1 + str1;

        // Check if str2 is a substring of concatenatedStr
        return concatenatedStr.contains(str2);
    }

    public static void main(String[] args) {
        String str1 = "abcd";
        String str2 = "cdab";

        // Check if str2 is a rotation of str1
        if (isRotation(str1, str2)) {
            System.out.println(str2 + " is a rotation of " + str1);
        } else {
            System.out.println(str2 + " is not a rotation of " + str1);
        }
    }

}
