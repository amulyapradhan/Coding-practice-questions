package com.indo.test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class DuplicateNumbers {

    static void printDuplicates(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();
        for (int num : arr) {
            if (!set.add(num)) {
                // If the number is already in the set, it's a duplicate
                duplicates.add(num);
            }
        }

        if (duplicates.isEmpty()) {
            System.out.println("No duplicates found");
        } else {
            System.out.println("Duplicate numbers: " + duplicates);
        }
    }

    static void printDuplicate(int[] arr) {
        List<Integer> list = Arrays.stream(arr)
                                    .boxed()
                                    .collect(Collectors.toList());

        List<Integer> duplicates = list.stream()
                                       .collect(Collectors.groupingBy(i -> i))
                                       .entrySet()
                                       .stream()
                                       .filter(entry -> entry.getValue().size() > 1)
                                       .map(entry -> entry.getKey())
                                       .collect(Collectors.toList());

        if (duplicates.isEmpty()) {
            System.out.println("No duplicates found");
        } else {
            System.out.println("Duplicate numbers: " + duplicates);
        }
    }
    
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2, 5, 6, 3, 7, 8, 9, 1};
        printDuplicates(arr);
        printDuplicate(arr);
    }
}

