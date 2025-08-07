package com.indo.test;

public class MaxSubArray {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int subMax=subArrayMax(arr);
		System.out.println(subMax);

	}

	private static int subArrayMax(int[] arr) {
		int maxSum=arr[0];
		int sum=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(sum>=0) {
				sum+=arr[i];
			}
			else {
				sum=arr[i];
			}
			if(sum>maxSum) {
				maxSum=sum;
			}
		}
		return maxSum;
	}

}
