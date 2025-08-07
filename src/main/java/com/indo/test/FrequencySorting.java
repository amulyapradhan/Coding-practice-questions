package com.indo.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FrequencySorting {

	public static void main(String[] args) {
		int arr[]= {4,5,3,5,4,6,1};
		sortArray(arr);
		System.out.println(Arrays.toString(arr));

	}

	private static void sortArray(int[] arr) {
		Map<Integer,Integer> freqMap=new HashMap<>();
		
		//Adding values to hashmap  and counting the frequency of the element
		for(int num:arr) {
			freqMap.put(num, freqMap.getOrDefault(num, 0)+1);
		}
		
		// Converting Array to List
		List<Integer> list=new ArrayList<>();
		for(int num:arr) {
			list.add(num);
		}
		System.out.println(list);
		System.out.println(freqMap);
		//Sorting the Array based on Frequency
		Collections.sort(list,(a,b)->{
		Integer freqComp=Integer.compare(freqMap.get(b), freqMap.get(a));
		System.out.println("frequency:"+freqComp);
		if(freqComp!=0) {
			return freqComp; 
		}
		else{
			   return Integer.compare(a, b);
		    }
	   });
				
	   //Copying the list element to the Array		
		for(int i=0;i<arr.length;i++) {
			arr[i]=list.get(i);
		}
	}

}
