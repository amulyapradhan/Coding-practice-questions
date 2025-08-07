package com.indo.test;

public class PrimeNumbers {

    // Method to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Method to print all prime numbers in a given range
    public static void printPrimeNumbers(int start, int end) throws InvalidRangeException {
        if (start > end) {
            throw new InvalidRangeException("Invalid range: start (" + start + ") is greater than end (" + end + ").");
        }

        System.out.println("Prime numbers between " + start + " and " + end + ":");
        for (int i = start; i <= end; i++) {        	
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println(); 
    }

    public static void main(String[] args) {
        int start = 1;
        int end = 100;

        try {            
            printPrimeNumbers(start, end);
        } catch (InvalidRangeException e) {
            System.out.println(e.getMessage());
        }
    }
}
