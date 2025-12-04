package com.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagram {

	/*private class AnagramSolver {
		int index;
		String word;
		String sortedWord;

		public AnagramSolver(int index, String word) {
			this.index = index;
			this.word = word;
			this.sortedWord = sortWordString(word);
		}

		private String sortWordString(String word) {
			String retVal = "";
			char[] chars = word.toCharArray();
			Arrays.sort(chars);
			for (char item : chars) {
				retVal = retVal + item;
			}
			return retVal;
		}

		public int getIndex() {
			return this.index;
		}

		public String getSortedWord() {
			return this.sortedWord;
		}

		public String getWord() {
			return this.word;
		}
	}

	public static void main(String[] args) {
		String input = "cat dog tac sat tas god dog";
		GroupAnagram sol = new GroupAnagram();
		sol.setOfAnagrams(input);

	}

	public void setOfAnagrams(String inputString) {
		String[] arr = inputString.split(" ");
		List<AnagramSolver> anagramList = new ArrayList<>();
		for (int i = 0; i < arr.length; i++) {
			anagramList.add(new AnagramSolver(i, arr[i]));
		}
		anagramList.sort(Comparator.comparing(AnagramSolver::getSortedWord));
		for (AnagramSolver anagramSolver : anagramList) {
			System.out.print(anagramSolver.getWord() + " ");
		}
	}*/
	
	public static List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) return Collections.emptyList();
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] arr = s.toCharArray();
            Arrays.sort(arr);                 // sort chars of s -> canonical key
            String key = new String(arr);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }

    // quick test
    public static void main(String[] args) {
    	String input = "cat dog tac sat tas god dog";
        List<List<String>> groups = groupAnagrams(input.split(" "));
        System.out.println(groups);
    }

}
