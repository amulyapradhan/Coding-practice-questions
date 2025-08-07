package com.indo.java8;

import java.util.Arrays;
import java.util.List;

public class SumOfSquare {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(1,2,3,4,5);
		int sumOfSquare=number.stream().mapToInt(n->n*n).sum();
        System.out.println(sumOfSquare);
	}

}
