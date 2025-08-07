package com.indo.RepeatPractice;

public class ReverseString {

	public static void main(String[] args) {
		String inputString="hello world hii java";
		System.out.println("Original "+inputString);
		String reverseString=reverse(inputString);
        System.out.println("After Reverse "+reverseString);
	}

	private static String reverse(String inputString) {
		String[] str=inputString.split("\\s+");
		for(int i=0;i<str.length;i++) {
			str[i]=reverseString(str[i]);
		}
		return String.join(" ", str);		
	}

	private static String reverseString(String string) {
		char[] character=string.toCharArray();
		int right=character.length-1;
		int left=0;		
		
		while(left<right) {
			char temp=character[left];
			character[left]=character[right];
			character[right]=temp;
			left++;
			right--;
		}
		
		return new String(character);
	}

}
