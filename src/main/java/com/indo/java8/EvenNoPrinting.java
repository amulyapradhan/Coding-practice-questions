package com.indo.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EvenNoPrinting {

	public static void main(String[] args) {
		List<Integer> numbers= Arrays.asList(1,2,3,5,6,8,3,10);
		List<Integer>evenNumber=numbers.stream().filter(n->n%2==0).collect(Collectors.toList());
		System.out.println(evenNumber);
	}

}
