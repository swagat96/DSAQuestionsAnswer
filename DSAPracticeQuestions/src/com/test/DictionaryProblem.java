package com.test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class DictionaryProblem {

	/*public static Set<String> longestWord(String letters, Dictionary dict) {
		Set<String> result = ConcurrentHashMap.newKeySet();
		if (dict.contains(letters)) {
			result.add(letters);
		}
		String longestWord = "";
		for (String word : dict.getEntries()) {
			int flag = 1;
			for (char ch : word.toCharArray()) {
				if (letters.contains(String.valueOf(ch))) {
					flag = 1;
				} else {
					flag = 0;
					break;

				}
			}
			if (flag == 1 && word.length() >= longestWord.length()) {
				result.add(word);
			}
		}
		for (String word : result) {
			if (word.length() >= longestWord.length()) {
				longestWord = word;

			} else {
				result.remove(word);
			}
		}
		System.out.println(result);
		return result;
	}*/
	
	public static Set<String> longestWord(String letters, Dictionary dict) {
		Map<Character, Integer> avalible = buildFrequency(letters);
		Set<String> result = new HashSet<>();
		int maxLength = 0;
		for (String word : dict.getEntries()) {
			if (canBeFormWord(word, avalible)) {
				if (word.length() > maxLength) {
					maxLength = word.length();
					result.clear();
					result.add(word);
				} else if (word.length() == maxLength) {
					result.add(word);
				}
			}
		}
		return result;
	}

	private static boolean canBeFormWord(String word, Map<Character, Integer> avalible) {
		for (char ch : word.toCharArray()) {
			if (!avalible.containsKey(ch)) {
				return false;
			}
		}
		return true;
	}

	private static Map<Character, Integer> buildFrequency(String letters) {
		Map<Character, Integer> map = new HashMap<>();
		for (char ch : letters.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}
		return map;
	}

	public static boolean pass() {
		Dictionary dict = new Dictionary(new String[] { "to", "toe", "toes", "doe", "dog", "god", "dogs", "banana" });
		boolean result = new HashSet<String>(Arrays.asList("toes", "dogs")).equals(longestWord("osetdg", dict));
		return result;
	}

	public static void main(String[] args) {
		if (pass()) {
			System.out.println("Pass");
		} else {
			System.err.println("Fails");
		}
	}
}

class Dictionary {
	private String[] entries;

	public Dictionary(String[] entries) {
		this.entries = entries;
	}

	public boolean contains(String word) {
		return Arrays.asList(entries).contains(word);
	}

	public String[] getEntries() {
		return entries;
	}

	public void setEntries(String[] entries) {
		this.entries = entries;
	}

}
