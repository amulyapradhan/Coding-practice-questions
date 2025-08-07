package com.indo.test;

public class UserMainCode {
    public static int internNumber(int N, int P) {
        for (int k = 1; k <= N; k++) {
            int basePassword = 5000 * k;
            if (basePassword == P) {
                return k;
            }

            for (int day = 1; day < 50; day++) {
                int password = basePassword + day * (5000 + k);
                if (password == P) {
                    return k;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(internNumber(2, 5000));    // Expected: 1
        System.out.println(internNumber(10, 25003));   // Expected: 3
        System.out.println(internNumber(10, 20001));   // Expected: 3
        System.out.println(internNumber(5, 7501));    // Expected: -1
        System.out.println(internNumber(10, 70000));   // Expected: -1
        System.out.println(internNumber(3, 15000));   // Expected: 3
        System.out.println(internNumber(3, 20003));   // Expected: 3
        System.out.println(internNumber(3, 25006));   // Expected: 3

    }
}