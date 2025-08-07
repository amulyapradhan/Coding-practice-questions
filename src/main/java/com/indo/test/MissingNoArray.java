package com.indo.test;

import java.util.Arrays;
import java.util.Scanner;

public class MissingNoArray {

//	public static void main(String[] args) {  
//	      try (Scanner sc = new Scanner(System.in)) {
//			System.out.println("Enter the size of array: ");
//			  int n = sc.nextInt();
//			  int arr[] = new int[n];
//			  System.out.println("Enter " +(n-1)+ " array elements: ");
//			  for(int i=0; i<=n-2; i++) {
//			     arr[i] = sc.nextInt();
//			  }
//			  int sum = (n*(n+1))/2;
//			  int sumArr = 0;
//			  for(int i=0; i<=n-2; i++) {
//			     sumArr = sumArr+arr[i];
//			  }
//			  int missingNumber = sum-sumArr;
//			  System.out.println("Missing number is : "+missingNumber);
//			  System.out.println("Missing number is :"+findMissingNumber(arr));
//		}
//	   }
	
    static int findMissingNumber(int[] arr) {
        int n = arr.length + 1; 
        int expectedSum = n * (n + 1) / 2;
        int actualSum = Arrays.stream(arr).sum();
        return expectedSum - actualSum;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6, 3, 7, 8};
        int missingNumber = findMissingNumber(arr);
        System.out.println("Missing number: " + missingNumber);
    }
    
	}  


