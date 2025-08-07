package com.indo.java8;

import java.util.Arrays;

public class CommonElementTwoArray {

	public static void main(String[] args) {
		int firstArray[]= {1,1,2,2};
		int secondArray[]= {2,2,3,1};
		Arrays.stream(firstArray).filter(x->Arrays.stream(secondArray).anyMatch(y->x==y)).
		distinct().forEach(System.out::println);				
	}
	
	
	public static boolean areEqual(int[]arr1, int[]arr2) {
		int n=arr1.length;
		int m=arr2.length;
		if(n!=m) {
			return false;
		}
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		for(int i=0;i<n;i++) {
			if(arr1[i]!=arr2[i]) {
				return false;
			}
		}
	
      return true;
	}
}
