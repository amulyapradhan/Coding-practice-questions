package com.indo.test;

public class ElementSearch {

	public static void main(String[] args) {
		int[] arr= {1,2,3,5,6};
		int search=5;
		int ans=-1;
		for(int i=0;i<arr.length;i++) {
			// Condition for returning the presented value index
			if(arr[i]==search) {
				ans=i;
				break;
			}			
		}
		System.out.println(ans);
	}

}
