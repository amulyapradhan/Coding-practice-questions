package com.indo.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortStringList {

	public static void main(String[] args) {
		List<String> word=Arrays.asList("banana","apple","cherry","dates","grapes");
		List<String>sortedList=word.stream().sorted().collect(Collectors.toList());
		System.out.println(sortedList);
	}

}
