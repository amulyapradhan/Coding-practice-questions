package com.indo.string;

public class UmbrellaStarPattern {
    public static void main(String[] args) {
        int rows = 3; // Number of rows for the umbrella

        // Upper umbrella part
        for (int i = 1; i <= rows; i++) {
            // Print spaces
            for (int j = i; j < rows; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Handle of the umbrella
        for (int i = 0; i < 2; i++) { // Height of the straight handle
            for (int j = 1; j < rows; j++) {
                System.out.print(" ");
            }
            System.out.println("*");
        }

        // Bottom base part of the umbrella
        for (int i = 0; i < 1; i++) { // Base width
            for (int j = 0; j < rows - 1; j++) {
                System.out.print("*");
            }
            System.out.println("*");
        }
    }
}

