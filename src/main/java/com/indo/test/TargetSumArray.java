package com.indo.test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TargetSumArray {
	// Using Normal brutce 
	public static void findPairs(int[] arr, int targetSum) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i; j < arr.length; j++) {
                if (arr[i] + arr[j] == targetSum) {
                    System.out.println(arr[i] + ", " + arr[j]);
                }
            }
        }
    }

	//Using hashmap
	static void findPair(int[] arr, int target) {
	    Map<Integer, Integer> map = new HashMap<>();
	    boolean pairFound = false;
	    for (int i = 0; i < arr.length; i++) {
	        int complement = target - arr[i];
	        if (map.containsKey(complement)) {
	            System.out.println("Pair found: " + arr[map.get(complement)] + " and " + arr[i]);
	            pairFound = true;	           
	        }
	        map.put(arr[i], i);
	    }
	    if (!pairFound) {
	        System.out.println("Pair not found");
	    }
	}
	
	//Leetcode solution
	public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numToIndex = new HashMap<>();
        for (int index = 0; index < nums.length; index++) {
            int complement = target - nums[index];
            if (numToIndex.containsKey(complement)) {
                return new int[] {numToIndex.get(complement), index};
            }
            numToIndex.put(nums[index], index);
        }
        throw new IllegalArgumentException("No two sum solution");
    }
	
	static void findPair1(int[] arr, int target) {
        // Sort the array
        Arrays.sort(arr);
        int left = 0;
        int right = arr.length - 1;
        boolean pairFound = false;
        while (left < right) {
            int currentSum = arr[left] + arr[right];
            if (currentSum == target) {
                System.out.println("Pair found: " + arr[left] + " and " + arr[right]);
                // Move both pointers to find other pairs
                left++;
                right--;
                pairFound = true;
            } else if (currentSum < target) {
                // If the sum is less than the target, move the left pointer to the right
                left++;
            } else {
                // If the sum is greater than the target, move the right pointer to the left
                right--;
            }
        }
        if (!pairFound) {
            System.out.println("Pair not found");
        }
	}
    public static void main(String[] args) {
        int[] arr = {2, 4, 7, 5, 9, 10};
        int targetSum = 14;
        System.out.println("Pairs of integers whose sum is equal to " + targetSum + ":");
        findPairs(arr, targetSum);
        findPair(arr, targetSum);
        findPair1(arr, targetSum);
    }
}
