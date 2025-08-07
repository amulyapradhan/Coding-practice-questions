package com.indo.test;

public class UniqueElementArray {

	public static void main(String[] args) {
		
		int[] arr=  {6, 2 , 4 , 2 , 5 , 6,6 , 4 , 5, 1};
		int[] arr1= {6, 2 , 4 , 2 , 5 , 6,6 , 4 , 5, 1};
		System.out.println(uniqueElement(arr));
		System.out.println(uniqueElement1(arr1));

	}

	private static int uniqueElement(int[] arr) {
		int ans=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					arr[i]=-1;
					arr[j]=-1;
				}
			}
		}
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>ans) {
				ans=arr[i];				
			}
		}
		return ans;
	}
	
	
	private static int uniqueElement1(int[] arr) {
	    int ans = 0;
	    for (int i = 0; i < arr.length; i++) {
	        int count = 0;
	        // Count occurrences of arr[i]
	        for (int j = 0; j < arr.length; j++) {
	            if (arr[i] == arr[j]) {
	                count++;
	            }
	        }
	        // If occurrence is 1, it's unique
	        if (count == 1) {
	            ans = arr[i];
	            break; 
	        }
	    }
	    return ans;
	}

}
