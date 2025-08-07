package com.indo.test;

public class LastOccuranceEleement {
// Find Last occurance element index
	public static void main(String[] args) {
		int[] arr= {1,2,3,2,2,1,4,3,6,2};
        int x=2;
        System.out.println(lastOccuranceElementIndex(arr,x));
	}

private static int lastOccuranceElementIndex(int[] arr, int x) {
	int lastIndex=-1;
	for(int i=0;i<arr.length;i++) {
		if(arr[i]==x) {
			lastIndex=i;
		}
	}
	return lastIndex;
}

}
