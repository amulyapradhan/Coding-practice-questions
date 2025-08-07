package com.indo.RepeatPractice;

public class CharcterOccurance {

	public static void main(String[] args) {
		String s1="java programming";
		String c="a";
		String s2=s1.replaceAll(c, "");
		System.out.println(s2);
		System.out.println(s1.length()-s2.length());
	}

}
