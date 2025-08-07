package com.indo.test;

public class CheckSortedArray {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4};
		if(isSorted(arr)==true) {
			System.out.println("it is Sorted array");
		}
		else {
			System.out.println("it is not Sorted array");
		}
	}

	private static boolean isSorted(int[] arr) {
		boolean check=true;
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<arr[i-1]) {
				check=false;
			}
		}
		return check;
	}

}
