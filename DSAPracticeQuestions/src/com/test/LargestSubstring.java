package com.test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LargestSubstring {

	public static void main(String[] args) {
		String str = "aaabcbdeaf";
		Map<Character, Integer> map = new HashMap<>();
		Set<Character> set = new HashSet<Character>();
		int left = 0, maxLen = 0, startIndex = 0;
		for (int right = 0; right < str.length(); right++) {
			char c = str.charAt(right);
			if (map.containsKey(c) && map.get(c) >= left) {//map.get(a)=0,1,map.get(b)=0,
                left = map.get(c) + 1;//1,2
            }

			map.put(c, right);//(a,0),(a,1),(a,2),(b,3),(c,4),(b,5)

			if (right - left + 1 > maxLen) {
				maxLen = right - left + 1;//1,2,3,6
				startIndex = left;//0,2,2,1,0
			}
		}
		System.out.println(str.substring(startIndex, startIndex + maxLen));
	}

}
