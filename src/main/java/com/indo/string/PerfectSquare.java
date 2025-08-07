package com.indo.string;

public class PerfectSquare {
static boolean perfectSquare(double x) {
	double sqrt=Math.sqrt(x);
	double perfectSqr=sqrt-Math.floor(sqrt);
	return (perfectSqr==0);
}

public static void main(String args[]) {	
    boolean number=perfectSquare(5);
    if(number==true) {
    	System.out.println("this is a perfect square");
    }
    else {
    	System.out.println("this is not a perfect square");
    }

}
}
