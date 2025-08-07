package com.indo.test;

public class MaxCnsucativeOnes {

	public static void main(String[] args) {
		int arr[]= {1,1,0,0,2,1,1,1,0};
        int max=findMaxConsucative(arr);
        System.out.println(max);
	}

	private static int findMaxConsucative(int[] arr) {
		int count=0;
		int maxCount=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=1) {
				count=0;
			}
			else {
				count++;
				maxCount=Math.max(maxCount, count);
			}
		}
		return maxCount;
		
		
	}

}
