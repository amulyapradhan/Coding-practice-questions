package com.indo.RepeatPractice;

import java.util.HashMap;
import java.util.Map;

public class OccuranceString {

	public static void main(String[] args) {
		String inputString="java is a programming language";
		occurances(inputString);
	}

	private static void occurances(String inputString) {
		Map<Character,Integer> freqMap=new HashMap<>();
		String charactor=inputString.toLowerCase();
		
		for(char ch:charactor.toCharArray()) {
			if(Character.isLetter(ch)) {
			  freqMap.put(ch, freqMap.getOrDefault(ch,0)+1);
		    }
		}
		for(char ch:freqMap.keySet()) {
			
			if(freqMap.get(ch)>1) {
				System.out.println(ch);
			}
			 //System.out.println(ch+"=" + freqMap.get(ch));
		 }
		
	}

}
