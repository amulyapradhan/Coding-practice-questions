package com.indo.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test2 {
	//Input: arr[] = [1, 2, 0, 4, 3, 0, 5, 0]
	public static void main(String []args) {
	int [] arr= {1, 2, 0, 4, 3, 0, 5, 0};
	int n=arr.length;
	int j=0;
	for(int i=0;i<n;i++) {
		if(arr[i]!=0) {
			arr[j]=arr[i];
			j++;
		}
	}
	while(j<n) {
		arr[j]=0;
		j++;
	}
	for(int num:arr) {
		System.out.println(num +" ");
	}		
   }
	
	public static void java8() {
        int[] arr = {1, 2, 0, 4, 3, 0, 5, 0};

        List<Integer> result = Stream.concat(
                Arrays.stream(arr).boxed().filter(num -> num != 0),
                Arrays.stream(arr).boxed().filter(num -> num == 0)
        ).collect(Collectors.toList());

        System.out.println(result); 
    }	
}



