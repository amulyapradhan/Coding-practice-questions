package com.indo.java8;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ListOfStringLengthCount {

	public static void main(String[] args) {
		List<String> list=Arrays.asList("dog","cat","elephant","rabbit","fox","girraf","ant","zebra","owl");
        
		Map<Integer,Integer> groupByLength= new HashMap<>();
        
        for(String str:list) {
        	int length=str.length();
        	groupByLength.put(length, groupByLength.getOrDefault(length, 0)+1);
        }
        
        for(Map.Entry<Integer, Integer> entry:groupByLength.entrySet()) {
        	System.out.println("String of Length"+entry.getKey()+":"+entry.getValue());
        }
        
        //java 8
        Map<Integer,Long> groupByLength1= list.stream().collect(Collectors.groupingBy(String::length,Collectors.counting()));
        groupByLength1.forEach((length,count)->System.out.println("String of Length"+length+":"+count));
        
      //Lambda
        Map<Integer,Long> groupByLength2= list.stream().collect(Collectors.groupingBy(s->s.length(),Collectors.counting()));
        groupByLength2.forEach((length,count)->System.out.println("String of Length"+length+":"+count));
	}
	

}
