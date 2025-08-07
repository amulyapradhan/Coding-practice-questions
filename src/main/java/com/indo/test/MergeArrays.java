package com.indo.test;

import java.util.Arrays;

public class MergeArrays {

    static int[] mergeArrays(int[] arr1, int[] arr2) {
        int[] mergedArray = new int[arr1.length + arr2.length];

        int index = 0;

        // Copy elements from the first array
        for (int num : arr1) {
            mergedArray[index++] = num;
        }

        // Copy elements from the second array
        for (int num : arr2) {
            mergedArray[index++] = num;
        }

        return mergedArray;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {6, 7, 8, 9, 10};

        System.out.println("Array 1: " + Arrays.toString(arr1));
        System.out.println("Array 2: " + Arrays.toString(arr2));

        // Merge arrays into a third array
        int[] mergedArray = mergeArrays(arr1, arr2);

        System.out.println("Merged Array: " + Arrays.toString(mergedArray));
    }
}

