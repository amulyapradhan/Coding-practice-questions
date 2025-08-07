package com.indo.RepeatPractice;

import com.indo.test.InvalidRangeException;

public class PrimeNum {

	public static void main(String[] args) {
		int start =1;
		int end =100;
		try {
			printPrimeNo(start,end);
		}
		catch(InvalidRangeException e){
			System.out.println(e.getMessage());			
		}
	}

	public static void printPrimeNo(int start, int end) throws InvalidRangeException{		
		if(start>end) {
			new InvalidRangeException("Start no "+start +" is greater than End"+end);
		}
		for(int i=start;i<end; i++) {
			if (isPrime(i)) {
				System.out.println(i+ "");
			}
		}
		System.out.println();
	}

	public static boolean isPrime(int num) {
		if(num<=1) {
			return false;
		}		 
		for(int i=2;i*i<=num;i++) {
			if(num%i==0) {
				return false;
			}
		}		
		return true;
	}

}
