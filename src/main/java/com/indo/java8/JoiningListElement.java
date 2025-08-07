package com.indo.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoiningListElement {

	public static void main(String[] args) {
		List<String> words=Arrays.asList("banana","apple","cherry","date","grapes");
		String afterJoining=words.stream().collect(Collectors.joining(" "));
        System.out.println(afterJoining);
	}

}
