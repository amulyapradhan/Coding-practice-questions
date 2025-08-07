package com.indo.test;

import java.util.Scanner;
public class DuplicateNArray {	
		 public static void main(String[] args) {  
		      try (Scanner sc = new Scanner(System.in)) {
				System.out.println("Enter the size of array: ");
				  int n = sc.nextInt();
				  int arr[] = new int[n];
				  System.out.println("Enter " +n+ " array elements between 0 to "+(n-1));
				  for(int i=0; i<n; i++) {
				     arr[i] = sc.nextInt();
				 }
				  int count=0;
				  for(int i=0; i<n-1; i++) {
				      if(arr[i]==arr[i+1]){		        	  
				    	  System.out.println(arr[i] +" is duplicate number ");
				    	  count++;
				      }
//		          if(count==2) {
//		          System.out.println(arr[i] +" is Second duplicate number ");
//		          }		          
				    }
				  if(count==0){
					  System.out.println(" No duplicate number "); 
				  }
			}
		 }
		 

	}


