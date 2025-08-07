package com.indo.test;

import java.util.Random;

public class RandomSumStop {

	public static void main(String[] args) {
		Random rand=new Random();
		while(true) {
			int num1=rand.nextInt(500)+1;
			int num2=rand.nextInt(500)+1;
			int sum=num1+num2;
			System.out.println("Num1: " + num1 + ", Num2: " + num2 + ", Sum: " + sum);
			if(sum%100==0) {
				System.out.println("sum is divisible by 100 so stopped");
				break;
			}
		}

	}

}
