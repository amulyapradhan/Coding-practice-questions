package com.indo.test;

public class FibonacciSeries {

    
    public static void printFibonacci(int n) throws InvalidInputException {
        if (n < 0) {
            throw new InvalidInputException("Invalid input: n (" + n + ") cannot be negative.");
        }
        System.out.println("Fibonacci series up to " + n + " terms:");
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println(); 
    }

    public static void main(String[] args) {
        int n = 10; 
        try {
            printFibonacci(n);
        } catch (InvalidInputException e) {
            System.err.println(e.getMessage());
        }
    }
}
