package com.indo.test;

import java.util.Arrays;

public class SecondLargestInArray {

    static int findSecondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            System.out.println("Array should have at least two elements.");
            return -1; // Indicating an error or no second largest value
        }

        Arrays.sort(arr); // Sort the array in ascending order

        return arr[arr.length - 2]; // The second last element is the second largest
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 3, 7, 4, 6};

        int secondLargest = findSecondLargest(arr);

        if (secondLargest != -1) {
            System.out.println("Second Largest number: " + secondLargest);
        }
    }
}

