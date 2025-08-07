package com.indo.test;

public class StrictlyGreaterElement {

	public static void main(String[] args) {
		int[] arr= {2,3,5,6,8,9,7,10};
        int x=5;
        System.out.println(strictGreaterElement(arr,x));
	}

	private static int strictGreaterElement(int[] arr, int x) {
		int count=0;
		for (int i=0;i<arr.length;i++) {
			if(arr[i]>x) {
				count++;
			}
		}
		return count;
	}

}
