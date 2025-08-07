package com.indo.test;

import java.util.HashMap;
import java.util.Map;

public class MajorityElementArray {

	public static void main(String[] args) {
		int[] arr = {5, 5, 8, 8, 8, 8, 1,3,2,4,6};
        int majorityElement = findMajorityElement(arr);
        System.out.println(majorityElement);
	}

    private static int findMajorityElement(int[] arr) {		
		Map<Integer,Integer> map= new HashMap<Integer,Integer>();
		int max=arr[0];
		for(int i: arr) {
			if(map.containsKey(i)) {
				map.put(i,map.getOrDefault(i,0)+1);
				if(map.get(max) < map.get(i)){
					max=i;
				}
			}
			else {
				map.put(i,1);
			}
		}
		
		return max;
	}  
}
