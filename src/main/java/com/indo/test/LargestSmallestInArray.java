package com.indo.test;

import java.util.Arrays;

public class LargestSmallestInArray {

    static void findLargestAndSmallest(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Array is empty.");
            return;
        }

        int smallest = arr[0];
        int largest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            } else if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        System.out.println("Smallest number: " + smallest);
        System.out.println("Largest number: " + largest);
    }

    
    static void findLargestAndSmallest1(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Array is empty.");
            return;
        }

        int smallest = Arrays.stream(arr).min().getAsInt();
        int largest = Arrays.stream(arr).max().getAsInt();

        System.out.println("Smallest number: " + smallest);
        System.out.println("Largest number: " + largest);
    }
    
    
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 3, 7, 4, 6};
        findLargestAndSmallest(arr);
        findLargestAndSmallest1(arr);
    }
}

