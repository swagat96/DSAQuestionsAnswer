package com.test.mock;

import java.util.LinkedHashMap;
import java.util.stream.Collectors;

/* Implement a run length encoding function.
* For a string input the function returns output encoded as follows:
*
* "a"     -> "a1"
* "aa"    -> "a2"
* "aabbb" -> "a2b3"
* "aabbbaaabababab"  ->  "a2b3a3b1a1b1a1b1a1b1"
*/

/**
 * input = aababc
 */
public class CountCharacter {

	public static void main(String[] args) {
		String str = "aababc";
		System.out.println(frequncyCal(str));
		System.out.println(countChar(str));
	}

	private static String countChar(String str) {
		int counter = 1;
		StringBuilder builder = new StringBuilder();
		
		if (str == null || str.isEmpty()) {
			return "Invalid String";
		}
		
		char prevChar = str.charAt(0);
		for (int i = 1; i < str.length(); i++) {
			char currentChar = str.charAt(i);
			if (currentChar == prevChar) {
				counter++;
			} else {
				builder.append(prevChar).append(counter);
				prevChar = currentChar;
				counter = 1;
			}
		}
		builder.append(prevChar).append(counter);
		return builder.toString();
	}
	
	private static String frequncyCal(String str) {
		if (str == null || str.isEmpty()) {
			return "Invalid String";
		}
		
		LinkedHashMap<Character, Long> frequencyMap = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c->c, LinkedHashMap::new,Collectors.counting()));
		
		return frequencyMap.entrySet().stream().map(e -> e.getKey()+""+e.getValue()).collect(Collectors.joining());
	}
	

}
