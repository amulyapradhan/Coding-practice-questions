package com.indo.LeetcodePractice;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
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

    public static void main(String[] args) {
        TwoSum solution = new TwoSum();
        
        // Example 1
        int[] result1 = solution.twoSum(new int[]{2, 7, 11, 15}, 9);
        System.out.println("Output: [" + result1[0] + ", " + result1[1] + "]");  // Output: [0, 1]

        // Example 2
        int[] result2 = solution.twoSum(new int[]{3, 2, 4}, 6);
        System.out.println("Output: [" + result2[0] + ", " + result2[1] + "]");  // Output: [1, 2]

        // Example 3
        int[] result3 = solution.twoSum(new int[]{3, 3}, 6);
        System.out.println("Output: [" + result3[0] + ", " + result3[1] + "]");  // Output: [0, 1]
    }
}

