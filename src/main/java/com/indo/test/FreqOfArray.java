package com.indo.test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class FreqOfArray {	
	
	    public static int a;
		public static void Freq(int arr[],int n,int p) {
			Map<Integer, Integer> map = new HashMap<>();
			
			for(int i=0;i<n;i++) {
				int num = arr[i];
				if(num>=1&&num<=n) {
					map.put(num, map.getOrDefault(num, 0)+1);
				}
			}
			
			for(int i=0;i<n;i++) {
				arr[i]=map.getOrDefault(i+1, 0);
			}
		}
		
		public static void main(String[] args) {
			int[] arr  = {2,3,2,3,5};
			 Freq(arr, 5, 5);
			 System.out.println(Arrays.deepToString(new Object[] {arr}));						
		}
}

class F {
	public static void main(String[] args) {
		FreqOfArray a1 =new FreqOfArray();
		 System.out.println((a1.a = 100) + "," + (a1.a = 200));
					
	}
	
}

