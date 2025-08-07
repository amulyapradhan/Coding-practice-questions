package com.indo.test;

public class LeaderElementArray {

    public static void main(String[] args) {
        int arr[] = {8, 11, 5, 11, 7, 6, 3};
        checkingLeader(arr);
    }

    private static void checkingLeader(int[] arr) {
        // Print the last element because it is always a leader
        int n = arr.length;
        int maxFromRight = arr[n - 1];
        System.out.print(maxFromRight + " ");
        
        // Traverse the array from the second last element to the first element
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] > maxFromRight) {
                maxFromRight = arr[i];
                System.out.print(maxFromRight + " ");
            }
        }
    }
}

