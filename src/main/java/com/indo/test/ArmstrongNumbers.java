package com.indo.test;

public class ArmstrongNumbers {

	// Method to check if a number is an Armstrong number
    public static boolean isArmstrong(int num) {
        int originalNum = num;
        int sum = 0;
        int numberOfDigits = String.valueOf(num).length();

        while (num != 0) {
            int digit = num % 10;
            sum += Math.pow(digit, numberOfDigits);
            num /= 10;
        }

        return sum == originalNum;
    }

    // Method to print all Armstrong numbers in a given range
    public static void printArmstrongNumbers(int start, int end) throws InvalidRangeException {
        if (start > end) {
            throw new InvalidRangeException("Invalid range: start (" + start + ") is greater than end (" + end + ").");
        }

        System.out.println("Armstrong numbers between " + start + " and " + end + ":");
        for (int i = start; i <= end; i++) {
            if (isArmstrong(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int start = 1;
        int end = 10000;

        try {
            // Print all Armstrong numbers in the specified range
            printArmstrongNumbers(start, end);
        } catch (InvalidRangeException e) {
            System.err.println(e.getMessage());
        }
    }
}
