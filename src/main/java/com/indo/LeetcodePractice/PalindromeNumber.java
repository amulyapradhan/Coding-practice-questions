package com.indo.LeetcodePractice;

public class PalindromeNumber {
    public boolean isPalindrome(int x) {
        // Early return for negative numbers and numbers ending in 0 but not 0 itself
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversedHalf = 0;
        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;
            x /= 10;
        }

        // For odd length numbers, we discard the middle digit by reversedHalf/10
        return x == reversedHalf || x == reversedHalf / 10;
    }

    public static void main(String[] args) {
        PalindromeNumber solution = new PalindromeNumber();
        
        // Example 1
        System.out.println(solution.isPalindrome(121));  // Output: true

        // Example 2
        System.out.println(solution.isPalindrome(-121)); // Output: false

        // Example 3
        System.out.println(solution.isPalindrome(10));   // Output: false
    }
}

