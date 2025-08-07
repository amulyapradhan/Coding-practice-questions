package com.indo.test;

public class InPlaceReverseArray {

    static void reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            // Swap elements at start and end indices
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            // Move indices towards the center
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.println("Original array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println(); 

        // Reverse the array in-place
        reverseArray(arr);

        System.out.println("Array after in-place reversal:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println(); 
    }
}

