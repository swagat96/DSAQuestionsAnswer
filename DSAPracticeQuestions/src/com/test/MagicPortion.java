package com.test;

public class MagicPortion {

	private static int minimalSteps(String ingredients) {
		ingredients = "ABCABCABC";
		String res = "";
		for (int i = 0; i < ingredients.length(); i++) {
			if (!res.contains(String.valueOf(ingredients.charAt(i)))) {
				res = res.concat(String.valueOf(ingredients.charAt(i)));
			} else if (res.charAt(res.length() - 1) != '*') {
				res = res.concat("*");
			}
		}
		System.out.println(res);
		return res.length();
	}

	public static void main(String[] args) {

		if (minimalSteps("ABCDABCE") == 6 && minimalSteps("ABCABCE") == 5) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
		}
	}

}
