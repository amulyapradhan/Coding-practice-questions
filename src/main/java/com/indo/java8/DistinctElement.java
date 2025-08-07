package com.indo.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctElement {

	public static void main(String[] args) {
		List<Integer> numbers=Arrays.asList(1,1,22,2,2,5,6,4);
		List<Integer>distinctList=numbers.stream().distinct().collect(Collectors.toList());
		System.out.println(distinctList);

        }
	}

