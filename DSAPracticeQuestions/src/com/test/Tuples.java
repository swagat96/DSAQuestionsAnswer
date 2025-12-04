package com.test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Tuples {

	/*public static HashSet<String> uniqueTuples(String input, int len) {
		HashSet<String> result = new HashSet<String>();
		if (input.length() >= len) {
			for (int i = 0; i < input.length(); i++) {
				String str = String.valueOf(input.charAt(i));
				for (int j = 0; j < input.length(); j++) {
					if (i != j) {
						if (str.length() < len) {
							str = str.concat(String.valueOf(input.charAt(j)));
						}

						if (str.length() == len) {
							result.add(str);
							str = String.valueOf(input.charAt(i));
						}
					}
				}
			}
		}
		return result;
	}

	public static void main(String[] args) {
		String input = "aab";
		HashSet<String> result = uniqueTuples(input, 2);

		if (result.contains("aa") && result.contains("ab")) {
			System.out.println("Test passed.");

		} else {
			System.out.println("Test failed.");
		}
	}*/
	
	public static Set<String> uniqueTuples(String input, int k) {
		Map<Character, Integer> freq = new HashMap<>();
		for (char c : input.toCharArray()) {
			freq.put(c, freq.getOrDefault(c, 0) + 1);
		}

		Set<String> result = new HashSet<>();
		backtrack(freq, new StringBuilder(), k, result);
		return result;
	}

	private static void backtrack(Map<Character, Integer> freq, StringBuilder path, int k, Set<String> result) {
		if (path.length() == k) {
			result.add(path.toString());
			return;
		}
		for (char c : freq.keySet()) {
			int count = freq.get(c);
			if (count > 0) {
				freq.put(c, count - 1);
				path.append(c);
				backtrack(freq, path, k, result);
				path.deleteCharAt(path.length() - 1);
				freq.put(c, count);
			}
		}
	}

	public static void main(String[] args) {
		System.out.println(uniqueTuples("aab", 2)); // [aa, ab, ba]
	}

}
