package com.indo.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupListElementByLength {
// input:{"banana","apple","cherry","date","grapes"}
// output:{4=[date], 5=[apple], 6=[banana, cherry, grapes]}
	public static void main(String[] args) {
		List<String> word=Arrays.asList("banana","apple","cherry","date","grapes");
		Map<Integer, List<String>> collect = word.stream().collect(Collectors.groupingBy(String::length));
        System.out.println("Grouping Length ="+ collect);
		
        
        List<String> list=Arrays.asList("dog", "cat", "tiger", "lion", "cow", "bat");
   	    Map<Integer,List<String>> lists=list.stream().collect(Collectors.groupingBy(w->w.length()));
   	    lists.forEach((len,li)->System.out.println(li +" "+len));
	}
}
