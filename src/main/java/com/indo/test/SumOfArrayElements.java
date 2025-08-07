package com.indo.test;

public class SumOfArrayElements {

    static int calculateSum(int[] arr) {
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        return sum;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        System.out.println("Array elements:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println(); // Move to the next line after printing the array

        // Calculate the sum of array elements
        int sum = calculateSum(arr);

        System.out.println("Sum of array elements: " + sum);
    }
}

