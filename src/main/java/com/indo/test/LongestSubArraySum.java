package com.indo.test;

import java.util.HashMap;
import java.util.Map;

public class LongestSubArraySum {

	public static int longestSubArrayLength(int[] nums, int k) {
        int maxLength = 0;
        int currentSum = 0;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            currentSum += nums[right];

            while (currentSum > k) {
                currentSum -= nums[left];
                left++;
            }

            if (currentSum == k) {
                maxLength = Math.max(maxLength, right - left + 1);
            }
        }

        return maxLength;
    }

	public static int longestSubArrayLength1(int[] nums, int k) {
        int maxLength = 0;
        int currentSum = 0;
        Map<Integer, Integer> sumIndexMap = new HashMap<>();
        sumIndexMap.put(0, -1);

        for (int i = 0; i < nums.length; i++) {
            currentSum += nums[i];

            if (sumIndexMap.containsKey(currentSum - k)) {
                maxLength = Math.max(maxLength, i - sumIndexMap.get(currentSum - k));
            }

            if (!sumIndexMap.containsKey(currentSum)) {
                sumIndexMap.put(currentSum, i);
            }
        }

        return maxLength;
    }
	
	
    public static void main(String[] args) {
        int[] nums1 = {10, 5, 2, 7, 1, 9};
        int k1 = 15;
        System.out.println("Output for Example 1: " + longestSubArrayLength(nums1, k1));
        
        int[] nums2 = {1, 2, 3,4};
        int k2 = 6;
        System.out.println("Output for Example 2: " + longestSubArrayLength(nums2, k2));
        System.out.println("Output for Example 1: " + longestSubArrayLength1(nums1, k1));
        System.out.println("Output for Example 2: " + longestSubArrayLength1(nums2, k2));
        
    }

}
