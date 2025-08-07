package com.indo.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveWordList {

	public static void main(String[] args) {
		List<String> words=Arrays.asList("banana","apple","cherry","date","grapes");
		String removeWord="a";
		List<String> afterRemoveList = words.stream().filter(word->(!word.contains(removeWord))).
				collect(Collectors.toList());
        System.out.println("List After Remove =" +afterRemoveList);
	}
}
