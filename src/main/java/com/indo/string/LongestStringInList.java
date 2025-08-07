package com.indo.string;

import java.util.ArrayList;
import java.util.List;

public class LongestStringInList {
    public static void main(String[] args) {
        List<String> strings = new ArrayList<>();
        strings.add("apple");
        strings.add("banana");
        strings.add("pineapplee");
        strings.add("grape");
        strings.add("watermelon");

        String longestString = findLongestString(strings);
        System.out.println("Longest String: " + longestString);
    }

    private static String findLongestString(List<String> strings) {
        if (strings == null || strings.isEmpty()) {
            return "List is empty";
        }

        String longest = "";
        for (String str : strings) {
            if (str.length() > longest.length()) {
                longest = str;                
            }
            else if(str.length() == longest.length()) {
            	System.out.println(str);
            }
            
        }
        return longest;
    }
}

