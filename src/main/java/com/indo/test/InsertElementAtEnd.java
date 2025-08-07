package com.indo.test;

import java.util.Arrays;

public class InsertElementAtEnd {

    static int[] insertElementAtEnd(int[] arr, int element) {
        int[] newArray = Arrays.copyOf(arr, arr.length + 1);
        newArray[newArray.length - 1] = element;
        return newArray;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        System.out.println("Original array:");
        System.out.println(Arrays.toString(arr));

        int elementToAdd = 6;

        // Insert the element at the end of the array
        arr = insertElementAtEnd(arr, elementToAdd);

        System.out.println("Array after inserting element at the end:");
        System.out.println(Arrays.toString(arr));
    }
}

