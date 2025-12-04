package com.test;

import java.util.ArrayList;
import java.util.List;

public class MidPointBetweenTwoWords {

	public static void main(String[] args) {
		String str = "Example we just made up we";
		String word1 = "we", word2 = "just";

		System.out.println(findLength(str, word1, word2));
	}

	private static int findLength(String doc, String word1, String word2) {
		doc = doc.toLowerCase();
		word1 = word1.toLowerCase();
		word2 = word2.toLowerCase();
		List<Integer> word1MidPoints = findMidPoints(doc, word1);
		List<Integer> word2MidPoints = findMidPoints(doc, word2);

		int minLength = Integer.MAX_VALUE;
		for (int w1 : word1MidPoints) {
			for (int w2 : word2MidPoints) {
				minLength = Math.min(minLength, Math.abs(w1 - w2));
			}
		}
		return minLength;
	}

	private static List<Integer> findMidPoints(String doc, String word) {
		List<Integer> midPointList = new ArrayList<Integer>();
		int index = 0;
		while ((index = doc.indexOf(word, index)) != -1) {
			midPointList.add(index + (word.length() / 2));
			index += word.length();
		}

		return midPointList;
	}

}
