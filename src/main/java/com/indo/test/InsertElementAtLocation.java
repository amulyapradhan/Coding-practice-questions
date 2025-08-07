package com.indo.test;

import java.util.Arrays;

public class InsertElementAtLocation {

    static int[] insertElementAtLocation(int[] arr, int element, int index) {
        if (index < 0 || index > arr.length) {
            System.out.println("Invalid index. Cannot insert element.");
            return arr;
        }

        int[] newArray = new int[arr.length + 1];

        for (int i = 0, j = 0; i < newArray.length; i++) {
            if (i == index) {
                newArray[i] = element;
            } else {
                newArray[i] = arr[j++];
            }
        }

        return newArray;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        System.out.println("Original array:");
        System.out.println(Arrays.toString(arr));

        int elementToAdd = 6;
        int insertionIndex = 4;

        // Insert the element at the specified index
        arr = insertElementAtLocation(arr, elementToAdd, insertionIndex);

        System.out.println("Array after inserting element at index " + insertionIndex + ":");
        System.out.println(Arrays.toString(arr));
    }
}

