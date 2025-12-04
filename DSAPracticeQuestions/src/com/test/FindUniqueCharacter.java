package com.test;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class FindUniqueCharacter {

	public static void main(String[] args) {
		String str = "aabdcce";
		Map<Character, Integer> map = new LinkedHashMap<>();
		for (char ch : str.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		for (Entry<Character, Integer> entrySet : map.entrySet()) {
			if (entrySet.getValue() == 1) {
				System.out.println(entrySet.getKey());
				break;
			}
		}
	}

}
