package com.indo.LeetcodePractice;
import java.util.HashMap;
import java.util.Map;

public class RomanToInteger {
    public int romanToInt(String s) {
        Map<Character, Integer> romanMap = new HashMap<>();
        romanMap.put('I', 1);
        romanMap.put('V', 5);
        romanMap.put('X', 10);
        romanMap.put('L', 50);
        romanMap.put('C', 100);
        romanMap.put('D', 500);
        romanMap.put('M', 1000);

        int total = 0;
        int length = s.length();
        for (int i = 0; i < length; i++) {
            int value = romanMap.get(s.charAt(i));
            if (i < length - 1 && value < romanMap.get(s.charAt(i + 1))) {
                total -= value;
            } else {
                total += value;
            }
        }

        return total;
    }

    public static void main(String[] args) {
        RomanToInteger solution = new RomanToInteger();
        
        // Example 1
        System.out.println(solution.romanToInt("III"));  // Output: 3

        // Example 2
        System.out.println(solution.romanToInt("LVIII"));  // Output: 58

        // Example 3
        System.out.println(solution.romanToInt("MCMXCIV"));  // Output: 1994
    }
}

