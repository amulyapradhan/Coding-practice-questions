package com.indo.string;

import java.util.HashMap;
import java.util.Map;

public class CharacterOccurrences {

    public static void countCharacterOccurrences(String str) {
        // Create a HashMap to store character occurrences
        Map<Character, Integer> charCountMap = new HashMap<>();

        // Convert the string to lowercase (optional, depends on case sensitivity requirement)
        str = str.toLowerCase();

        // Iterate through each character in the string and update its count in the map
        for (char ch : str.toCharArray()) {
            // Check if the character is a letter (optional, depends on requirements)
          //if (Character.isLetter(ch)) {
                charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
           // }
        }
        
        System.out.println("Character occurrences in the string:");
        for (char ch : charCountMap.keySet()) {
        	
        	// For Repeated Character printing only
        	
//        	if(charCountMap.get(ch)>1) {
//        		System.out.print(" " + ch);
//        	}
        	
        	//Each character occurrences printing
            System.out.println("'" + ch + "': " + charCountMap.get(ch));
        }      
        
        

        // Print character occurrences
//        System.out.println("Character occurrences in the string:");
//        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
//            System.out.println("'" + entry.getKey() + "': " + entry.getValue());
//        }
    }

    public static void main(String[] args) {
        String inputString = "Hello, World!@@";
        System.out.println("Input String:");
        System.out.println(inputString);

        // Count occurrences of each character in the string
        countCharacterOccurrences(inputString);
    }
   
    
}

