package com.indo.test;

import java.util.Arrays;

public class LeftRotateArray {

    static int[] leftRotateByTwo(int[] arr) {
        if (arr == null || arr.length < 4) {
            System.out.println("Array should have at least two elements. Cannot perform rotation.");
            return arr;
        }

        int n = arr.length;
        int d = 4; // Number of positions to rotate

        reverseArray(arr, 0, d - 1);
        System.out.println(Arrays.toString(arr));
        reverseArray(arr, d, n - 1);
        System.out.println(Arrays.toString(arr));
        reverseArray(arr, 0, n - 1);
        System.out.println(Arrays.toString(arr));

        return arr;
    }

    static void reverseArray(int[] arr, int start, int end) {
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
        int[] arr = {1,3,6,11,12,17};

        System.out.println("Original array:");
        System.out.println(Arrays.toString(arr));

        // Perform left rotation by two positions
        arr = leftRotateByTwo(arr);

        System.out.println("Array after left rotation by two positions:");
        System.out.println(Arrays.toString(arr));
    }
}

