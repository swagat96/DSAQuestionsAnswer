package com.test;

import java.util.ArrayList;
import java.util.List;

public class ShortestDistance {

	public static void main(String[] args) {
		String document = "ABC is XYZ";
		String word1 = "ABC";
		String word2 = "XYZ";

		document = document.toLowerCase();
		word1 = word1.toLowerCase();
		word2 = word2.toLowerCase();

		List<Double> w1MidPoints = getMidPoints(document, word1);
		List<Double> w2MidPoints = getMidPoints(document, word2);
		double shortest = document.length();
		for (double m1 : w1MidPoints) {
			for (double m2 : w2MidPoints) {
				shortest = Math.min(shortest, Math.abs(m1 - m2));
			}
		}
		System.out.println(shortest);

	}

	private static List<Double> getMidPoints(String document, String word) {
		List<Double> list = new ArrayList<>();
		int index = 0;

		while ((index = document.indexOf(word, index)) != -1) {
			list.add(index + (word.length() / 2.0));
			index = index + word.length();
		}
		return list;
	}

}
