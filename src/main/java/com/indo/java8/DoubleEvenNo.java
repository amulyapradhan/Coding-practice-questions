package com.indo.java8;

import java.util.Arrays;
import java.util.List;

public class DoubleEvenNo {
	public static void main(String[] args) {
		List<Integer> allNumber= Arrays.asList(1,2,3,4,6,7,8);
		 allNumber.stream().filter(n->n%2==0).map(no->no*2).forEach(System.out::println);
	}

}
