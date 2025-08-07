package com.indo.test;

import java.util.Arrays;

public class RightRotateArray {

    static int[] rightRotateByTwo(int[] arr) {
        if (arr == null || arr.length < 2) {
            System.out.println("Array should have at least two elements. Cannot perform rotation.");
            return arr;
        }

        int n = arr.length;
        int d = 2; // Number of positions to rotate

        reverseArray(arr, 0, n - 1); //10,9,8,7,6,5,4,3,2,1
        reverseArray(arr, 0, d - 1); //9,10,8,7,6,5,4,3,2,1
        reverseArray(arr, d, n - 1);//9,10,1, 2, 3, 4, 5, 6, 7, 8

        return arr;
    }

    static void reverseArray(int[] arr, int start, int end) {
        while (start < end) {
            // Swap elements at start and end indices
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            //Move indices towards the center
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,3,6,11,12,17};

        System.out.println("Original array:");
        System.out.println(Arrays.toString(arr));

        // Perform right rotation by two positions
        arr = rightRotateByTwo(arr);

        System.out.println("Array after right rotation by two positions:");
        System.out.println(Arrays.toString(arr));
    }
}

