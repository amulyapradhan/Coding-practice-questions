package com.indo.test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CommonElementsInArrays {

    public static void printCommonElements(int[] arr1, int[] arr2) {
        // Create sets to store elements of each array
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        // Add elements of first array to set1
        for (int num : arr1) {
            set1.add(num);
        }

        // Add elements of second array to set2
        for (int num : arr2) {
            set2.add(num);
        }

        // Find the intersection of the two sets (common elements)
        set1.retainAll(set2);

        // Print common elements
        System.out.println("Common elements between the two arrays:");
        for (int num : set1) {
            System.out.print(num+" ");
        }
    }

    
    
    public static void printCommonElement(int[] arr1, int[] arr2) {
        // Create sets to store elements of each array
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> commonElements = new HashSet<>();

        // Add elements of first array to set1
        for (int num : arr1) {
            set1.add(num);
        }

        // Check elements of second array against set1
        for (int num : arr2) {
            if (set1.contains(num)) {
                commonElements.add(num);
            }
        }

        // Print common elements
        System.out.println("Common elements between the two arrays:");
        for (int num : commonElements) {
            System.out.print(num+" ");
        }
    }
    
    
    public static void commonElements(int[] arr1, int[] arr2) {
        //Sort the arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Initialize indices for arr1 and arr2
        int i = 0, j = 0;

        // Find and print common elements
        System.out.println("Common elements between the two arrays:");
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] == arr2[j]) {
                System.out.print(arr1[i]+" ");
                i++;
                j++;
            } else if (arr1[i] < arr2[j]) {
                i++;
            } else {
                j++;
            }
        }
    }
    
    
    public static void commonElement(int[] arr1, int[] arr2) {
        System.out.println("Common elements between the two arrays:");
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    System.out.print(arr1[i]);
                    break; 
                }
            }
        }
    }
    
    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {3, 4, 5, 6, 7};
        
        // Print common elements between array1 and array2
        printCommonElements(array1, array2);
        printCommonElement(array1, array2);
        commonElements(array1, array2);
        commonElement(array1, array2);
    }
}

