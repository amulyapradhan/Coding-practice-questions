package com.indo.test;

import java.util.Arrays;

public class DeleteElementArray {

    static int[] deleteElement(int[] arr, int elementToDelete) {
        int indexToDelete = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == elementToDelete) {
                indexToDelete = i;
                break;
            }
        }

        if (indexToDelete == -1) {
            System.out.println("Element not found in the array. Cannot delete.");
            return arr;
        }

        int[] newArray = new int[arr.length - 1];
        int index=0;
        for (int i = 0; i < arr.length; i++) {
            if (i != indexToDelete) {
                newArray[index++] = arr[i];
            }
        }

        return newArray;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        System.out.println("Original array:");
        System.out.println(Arrays.toString(arr));

        int elementToDelete = 2;

        // Delete the specified element from the array
        arr = deleteElement(arr, elementToDelete);

        System.out.println("Array after deleting element " + elementToDelete + ":");
        System.out.println(Arrays.toString(arr));
    }
}

