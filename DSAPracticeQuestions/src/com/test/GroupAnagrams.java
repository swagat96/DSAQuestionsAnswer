package com.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {

	public static void main(String[] args) {
		String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
		Map<String, List<String>> map = new HashMap<>();
		for(String word : words) {
			char[] chArr=word.toCharArray();
			Arrays.sort(chArr);
			String key = new String(chArr);
			if(!map.containsKey(key)) {
				map.put(key, new ArrayList<String>());
			}
			map.get(key).add(word);
		}
		System.out.println(map.values());
	}

}
