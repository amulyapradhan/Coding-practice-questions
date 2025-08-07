package com.indo.RepeatPractice;

public class FibonacciSer {

	public static void main(String[] args) {
		int n=10;
		try {
			printFibonacci(n);
		}catch(InvalidInputException e) {
			System.out.println(e.getMessage());
		}
	}

	private static void printFibonacci(int n) throws InvalidInputException {
		if(n<0) {
			throw new InvalidInputException("invalid input Number " +n);
		}
		int a=0;
		int b=1;
		System.out.println("Fibbonacci Series Upto"+ n +"terms is" );
		for(int i =0;i<=n;i++) {
			System.out.print(a+" ");
			int next=a+b;
			a=b;
			b=next;
		}
	}

}
