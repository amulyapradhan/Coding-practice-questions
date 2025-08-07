package com.indo.test;

import java.util.Arrays;

public class PrintEvenNumbers {

	/*
	 * static void printEvenNumbers(int[] arr) {
	 * System.out.println("Even numbers in the array:");
	 * 
	 * for (int num : arr) { if (num % 2 == 0) { System.out.print(num + " "); } }
	 * 
	 * System.out.println(); // Move to the next line after printing the even
	 * numbers }
	 * 
	 * public static void main(String[] args) { int[] arr = {1, 2, 3, 4, 5, 6, 7, 8,
	 * 9, 10};
	 * 
	 * System.out.println("Array elements:"); for (int num : arr) {
	 * System.out.print(num + " "); } System.out.println(); // Move to the next line
	 * after printing the array
	 * 
	 * // Print all even numbers in the array printEvenNumbers(arr); }
	 */
	
	
	static int[] findEvenNumbers(int[] arr) {
        int count = 0;
        
        // Count the number of even numbers in the array
        for (int num : arr) {
            if (num % 2 == 0) {
                count++;
            }
        }
        
        // Create a new array to store even numbers
        int[] evenNumbers = new int[count];
        
        // Fill the new array with even numbers
        int index = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                evenNumbers[index] = num;
                index++;
            }
        }
        
        return evenNumbers;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("Array elements:");
        System.out.println(Arrays.toString(arr));

        // Find and store all even numbers in the array
        int[] evenNumbers = findEvenNumbers(arr);
        
        // Display the even numbers found in the array
        System.out.println("Even numbers in the array:");
        System.out.println(Arrays.toString(evenNumbers));
    }
}

