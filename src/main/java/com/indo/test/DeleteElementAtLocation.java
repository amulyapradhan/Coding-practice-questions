package com.indo.test;

import java.util.Arrays;

public class DeleteElementAtLocation {

    static int[] deleteElementAtLocation(int[] arr, int indexToDelete) {
        if (indexToDelete < 0 || indexToDelete >= arr.length) {
            System.out.println("Invalid index. Cannot delete element.");
            return arr;
        }

        int[] newArray = new int[arr.length - 1];

        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != indexToDelete) {
                newArray[j++] = arr[i];
            }
        }

        return newArray;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        System.out.println("Original array:");
        System.out.println(Arrays.toString(arr));

        int indexToDelete = 2;

        // Delete the element at the specified index
        arr = deleteElementAtLocation(arr, indexToDelete);

        System.out.println("Array after deleting element at index " + indexToDelete + ":");
        System.out.println(Arrays.toString(arr));
    }
}

