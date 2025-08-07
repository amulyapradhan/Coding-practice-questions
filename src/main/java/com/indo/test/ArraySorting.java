package com.indo.test;

import java.util.Arrays;

public class ArraySorting {

    static void insertionSort(int[] arr) {
        
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            // Move elements of arr[0..i-1] that are greater than key to one position ahead of their current position
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 3, 7, 4, 6};

        // Sorting the array using Insertion Sort
        insertionSort(arr);
        System.out.println("Sorted array in ascending order: " + Arrays.toString(arr));
    }
}

