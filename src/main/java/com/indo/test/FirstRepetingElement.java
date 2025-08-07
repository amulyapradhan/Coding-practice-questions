package com.indo.test;

public class FirstRepetingElement {

	public static void main(String[] args) {
		int[]arr= {1,2,2,1,3,4,3};
		System.out.println(firstRepeting(arr));
	}
	private static int firstRepeting(int[] arr) {
		int ans=-1;
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					return arr[i];					
				}
			}
		}
		return ans;
		
	}

}
