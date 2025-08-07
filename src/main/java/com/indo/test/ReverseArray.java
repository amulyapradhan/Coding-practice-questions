package com.indo.test;

public class ReverseArray {

    static void printArrayInReverse(int[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.println("Original array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println(); 
        System.out.println("Array in reverse order:");
        printArrayInReverse(arr);
        reverseArray(arr);
        printArray(arr);
    }

	private static void printArray(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		
	}

	private static void reverseArray(int[] arr) {
		int i=0 ; int j=arr.length-1;
		while(i<j) {
			swapInArray(arr,i,j);
			i++;
			j--;
		}
		
	}

	private static void swapInArray(int[] arr, int i, int j) {
		int temp=arr[i];
		 arr[i]=arr[j];
		 arr[j]=temp;		
	}
}

