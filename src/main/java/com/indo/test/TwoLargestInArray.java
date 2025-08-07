package com.indo.test;

import java.util.Arrays;
import java.util.IntSummaryStatistics;

public class TwoLargestInArray {

    static void findTwoLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            System.out.println("Array should have at least two elements.");
            return;
        }

        int firstLargest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > firstLargest) {
                secondLargest = firstLargest;
                firstLargest = num;
            } else if (num > secondLargest && num != firstLargest) {
                secondLargest = num;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("There is no second largest element.");
        } else {
            System.out.println("First Largest number: " + firstLargest);
            System.out.println("Second Largest number: " + secondLargest);
        }
    }

    
    // Using Steream api
    
    
    static void findTwoLargest1(int[] arr) {
        if (arr == null || arr.length < 2) {
            System.out.println("Array should have at least two elements.");
            return;
        }

        IntSummaryStatistics stats = Arrays.stream(arr).summaryStatistics();

        int firstLargest = stats.getMax();
        arr = Arrays.copyOfRange(arr, 0, arr.length - 1); // Exclude the largest element
        int secondLargest = Arrays.stream(arr).max().orElse(Integer.MIN_VALUE);

        System.out.println("First Largest number: " + firstLargest);
        System.out.println("Second Largest number: " + secondLargest);
    }
    
    
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 3, 7, 4, 6};

        findTwoLargest(arr);
    }
}

