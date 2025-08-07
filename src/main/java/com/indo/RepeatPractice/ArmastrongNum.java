package com.indo.RepeatPractice;

import com.indo.test.InvalidRangeException;

public class ArmastrongNum {

	public static boolean isArmastrong(int num) {
		int originalNum=num;
		int noOfdigit=String.valueOf(originalNum).length();
		int sum=0;
		while(num>0) {
			int digit=num % 10;
			sum+=Math.pow(digit, noOfdigit);
			num/=10;
		}		
		return originalNum==sum;		
	}	
	
	public static void PrintArmstrong(int start,int end) throws InvalidRangeException {
		if(start>end) {
			throw new InvalidRangeException("Invalid range: start (" + start + ") is greater than end (" + end + ").");
		}
		for(int i=start; i<=end; i++) {
			if(isArmastrong(i)) {
				System.out.println(i+ " ");
			}			
		}
		System.out.println();
	}
		
	public static void main(String[] args)  {
		int startingNo=1;
		int endNo=1000;
		 try {	        
			   PrintArmstrong(startingNo, endNo);
	        } catch (InvalidRangeException e) {
	            System.err.println(e.getMessage());
	        }
	    }
}
