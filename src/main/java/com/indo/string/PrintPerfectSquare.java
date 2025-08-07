package com.indo.string;

public class PrintPerfectSquare {

    public static double printPerfectSquareOrRoundedValue(int num) {
        double squareRoot = Math.sqrt(num);
        int roundedValue = (int) Math.ceil(squareRoot);

        if(squareRoot == (int) squareRoot) {           
            System.out.println("Perfect square number: " + num);
        } else {            
            System.out.println("Rounded-up value: " + (roundedValue-1));
        }
		return roundedValue;
    }
    public static void main(String[] args) {
    	double value=printPerfectSquareOrRoundedValue(11);
            System.out.println(value);
        }  
}

