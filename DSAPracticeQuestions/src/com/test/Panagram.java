package com.test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Panagram {

	public static void main(String[] args) {
		String str = "The quick brown fox jumps over the lazy dog";
		char charArray[] = str.toLowerCase().toCharArray();
		Map<Character, Integer> map = new HashMap<>();
		for (int i = 0; i < charArray.length; i++) {
			if (charArray[i] >= 'a' && charArray[i] <= 'z') {
				map.put(charArray[i], map.getOrDefault(map.get(charArray[i]), 0) + 1);
			}
		}
		Set<Character> keySet = map.keySet();
		if (keySet.size() == 26) {
			System.out.println("It is a panagram");
		} else {
			System.out.println("It is not a panagram");
		}
	}

}
