package com.indo.string;

public class NullPointExce {

	public static void main(String[] args) {
		String s1=null;
		try {
			s1.length();
		}catch(NullPointerException e){
			System.out.println(e.getMessage());
			
		}

	}

}
