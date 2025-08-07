package com.indo.test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MergeUniqueArrays {

    static int[] mergeArraysUnique(int[] arr1, int[] arr2) {
        int[] mergedArray = new int[arr1.length + arr2.length];

        int index = 0;

        //Copy unique elements from the first array
        for (int num : arr1) {
            if (!contains(mergedArray, index, num)) {
                mergedArray[index++] = num;
            }
        }

        //Copy unique elements from the second array
        for (int num : arr2) {
            if (!contains(mergedArray, index, num)) {
                mergedArray[index++] = num;
            }
        }

        // Resize the array to remove unused slots
        return Arrays.copyOf(mergedArray, index);
    }

    // Helper method to check if an array contains a specific value up to a given index
    static boolean contains(int[] array, int index, int value) {
        for (int i = 0; i < index; i++) {
            if (array[i] == value) {
                return true;
            }
        }
        return false;
    }

    
    static int[] mergeArraysUniqueSet(int[] arr1, int[] arr2) {
        Set<Integer> uniqueSet = new HashSet<>();

        // Add elements from the first array
        for (int num : arr1) {
            uniqueSet.add(num);
        }

        // Add elements from the second array
        for (int num : arr2) {
            uniqueSet.add(num);
        }

        // Convert the set to an array
        int[] mergedArray = new int[uniqueSet.size()];
        int index = 0;

        for (int num : uniqueSet) {
            mergedArray[index++] = num;
        }

        return mergedArray;
    }
    
    
    static int[] mergeArraysUniqueHashMap(int[] arr1, int[] arr2) {
        Map<Integer, Integer> uniqueMap = new HashMap<>();

        // Add elements from the first array
        for (int num : arr1) {
            uniqueMap.put(num, num);
        }

        // Add elements from the second array
        for (int num : arr2) {
            uniqueMap.put(num, num);
        }

        // Convert the map values to an array
        int[] mergedArray = new int[uniqueMap.size()];
        int index = 0;

        for (int num : uniqueMap.values()) {
            mergedArray[index++] = num;
        }
        return mergedArray;
    }
    
    
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {4, 5, 6, 7, 8};

        System.out.println("Array 1: " + Arrays.toString(arr1));
        System.out.println("Array 2: " + Arrays.toString(arr2));

        // Merge arrays into a third array with unique values
        int[] mergedArray = mergeArraysUnique(arr1, arr2);

        System.out.println("Merged Array with Unique Values: " + Arrays.toString(mergedArray));
    }
}

