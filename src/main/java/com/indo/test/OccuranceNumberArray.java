package com.indo.test;

public class OccuranceNumberArray {

	public static void main(String[] args) {
		int[] arr= {1,2,3,2,2,1,4,3,6,2};
		int x=2;
		System.out.println(countOccurances(arr,x));

	}
	private static int countOccurances(int[] arr, int x) {
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==x) {
				count++;
			}
		}
		return count;
	}

}
