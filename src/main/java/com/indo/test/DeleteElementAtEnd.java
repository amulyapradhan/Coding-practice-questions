package com.indo.test;

import java.util.Arrays;

public class DeleteElementAtEnd {

    static int[] deleteElementAtEnd(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Array is empty. Cannot delete element.");
            return arr;
        }

        int[] newArray = Arrays.copyOf(arr, arr.length - 1);

        return newArray;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        System.out.println("Original array:");
        System.out.println(Arrays.toString(arr));

        // Delete the element at the end of the array
        arr = deleteElementAtEnd(arr);

        System.out.println("Array after deleting element at the end:");
        System.out.println(Arrays.toString(arr));
    }
}

