package com.test;

public class AddFractions {

	private static int gcd(int a, int b) {
		return b == 0 ? a : gcd(b, a % b);
	}

	public static int[] addFractions(int[] fraction1, int[] fraction2) {
		int denominator = fraction1[1] * fraction2[1];
		int a = fraction2[1] * fraction1[0];
		int b = fraction1[1] * fraction2[0];
		int res = a + b;
		int g = gcd(res, denominator);
		res /= g;
		denominator /= g;
		return (new int[] { res, denominator });
	}

	public static void main(String[] args) {
		int[] result = addFractions(new int[] { 4, 6 }, new int[] { 2, 4 });

		if (result[0] == 7 && result[1] == 6) {
			System.out.println("Test passed.");
		} else {
			System.out.println("Test failed.");
		}
	}

}
