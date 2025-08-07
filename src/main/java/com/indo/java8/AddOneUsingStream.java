package com.indo.java8;

import java.util.Arrays;

public class AddOneUsingStream {
	
	public static void main(String[]args) {
    int[] arr= {5,10,15,20,25};
    int[]updatedArray=Arrays.stream(arr).map(n->n+1).toArray();
    System.out.println(Arrays.toString(updatedArray));
   
 }
}