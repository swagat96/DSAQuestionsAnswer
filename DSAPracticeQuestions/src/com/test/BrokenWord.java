package com.test;

import java.util.HashSet;
import java.util.Set;

public class BrokenWord {

	public static void main(String[] args) {
		String str = "Hello World";
		String brokenLetter = "ad";
		String[] strArray = str.toLowerCase().split(" ");
		int counter = 0;
		for (String word : strArray) {
			for (char ch : brokenLetter.toCharArray()) {
				if (word.contains(String.valueOf(ch))) {
					counter++;
					break;
				}
			}
		}
		
		Set<Character> brokenSet = new HashSet<>();
		for(char ch:brokenLetter.toCharArray()) {
			brokenSet.add(ch);
		}
		
		System.out.println(strArray.length - counter);
	}

}
