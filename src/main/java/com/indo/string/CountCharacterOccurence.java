package com.indo.string;

public class CountCharacterOccurence {

	public static void main(String[] args) {
		String s1 = "Java is java again java again";		 
        String c = "a";
        String s2=s1.replace(c, "");
        int strLength=s1.length()-s2.length();
        System.out.println(c+"="+strLength);
	}

}
