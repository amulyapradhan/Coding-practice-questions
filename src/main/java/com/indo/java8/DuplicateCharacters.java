package com.indo.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DuplicateCharacters {

	public static void main(String[] args) {
		String input="javaprogramming";
		List<String> duplicateCharacter = Arrays.stream(input.split(""))
			  .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
			  .entrySet().stream().filter(x->x.getValue()>1)
		      .map(Map.Entry::getKey)
		      .collect(Collectors.toList());		 
		System.out.println(duplicateCharacter);
		
		
		//first non repeating element
		String firstRepetingElement = Arrays.stream(input.split(""))
		  .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new ,Collectors.counting()))
		  .entrySet().stream().filter(x->x.getValue()==1).findFirst().get().getKey();
		System.out.println(firstRepetingElement);
		
		
		//Second highest number		
		int[] number= {1,5,6,8,9,18,11};
		Integer secondLargestElement = Arrays.stream(number).boxed()
				.sorted(Comparator.reverseOrder()).skip(1)
		        .findFirst().get();
		System.out.println(secondLargestElement);
		
				
		//Longest String in the Array
		String[] inputString = {"java","spring","springboot","microservivces"};
		String longestString = Arrays.stream(inputString).
		reduce((word1, word2)->word1.length()>word2.length()?word1:word2).get();
		System.out.println(longestString);
		
		//Printing Elements starts with 1
		 int[] numbers= {1,5,6,8,9,18,11};
		 List<String> numberStartsWithOne = Arrays.stream(numbers).boxed().map(s-> s+ " ")
		.filter(s ->s.startsWith("1")).collect(Collectors.toList());
		 System.out.println(numberStartsWithOne);
		 
		 //Skip and limit example
		 IntStream.range(1, 10).skip(1).limit(8).forEach(System.out::println);
		 
		 //String join method		 
		 List<String> arr= Arrays.asList("Amulya","is","form","odisha");
		 String join = String.join(" ",arr);
		 System.out.println(join);
		 
		 //important concept
		 String s1=new String("hello");
		 s1.concat("world");
		 System.out.println(s1);
	}	
}


