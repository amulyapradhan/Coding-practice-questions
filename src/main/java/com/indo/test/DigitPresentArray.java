package com.indo.test;

public class DigitPresentArray {

	public static void main(String[] args) {
		int[]arr= {1,2,11,12,123,3};
        for(int num:arr) {
        	if(contains(num)) {
        		System.out.print(num+" ");
        	}
        }
	}

	private static boolean contains(int num) {
		while(num > 0){
			if(num % 10==1){
				return true;
			}
			num /= 10;
		}
		return false;
	}

}