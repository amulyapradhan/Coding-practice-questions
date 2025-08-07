package com.indo.test;

public class ThirdLargestNumber {

    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 7, 1, 10, 3};
        int thirdLargest = findThirdLargest(arr);
        
        if (thirdLargest != Integer.MIN_VALUE) {
            System.out.println("The third largest element is: " + thirdLargest);
        } else {
            System.out.println("The array does not have a third largest element.");
        }
    }

    private static int findThirdLargest(int[] arr) {
        if (arr.length < 3) {
            return Integer.MIN_VALUE; 
        }

        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE, third = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                third = second;
                second = first;
                first = num;
            } else if (num > second && num != first) {
                third = second;
                second = num;
            } else if (num > third && num != second && num != first) {
                third = num;
            }
        }

        return third;
    }
}

