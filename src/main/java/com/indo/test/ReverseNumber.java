package com.indo.test;

public class ReverseNumber {

	public static void main(String[] args) {
		int number=123;
		reverseNumber(number);
	}

	private static void reverseNumber(int number) {
		int reverse=0;
		int digit=0;
		int originalNumber=number;
		while(number>0) {			
			digit=number%10;
			reverse=reverse*10+digit;
			number/=10;
		}
		System.out.println("Reverse no= "+reverse);		
		if(reverse==originalNumber) {
			System.out.println("This is a palliandrome no");
		}
		else {
			System.out.println("This is not a palliandrome no");
		}
	}
}
