package com.indo.test;

public class ArraySizeCheck {

    static boolean areArraysEqualSize(int[] arr1, int[] arr2) {
        return arr1.length == arr2.length;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {6, 7, 8, 9, 10};

        if (areArraysEqualSize(arr1, arr2)) {
            System.out.println("The size of the arrays is equal.");
        } else {
            System.out.println("The size of the arrays is not equal.");
        }
    }
}

