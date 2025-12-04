package com.test;

public class DotProductCode {

	public static int dotProduct(int[] array1, int[] array2) {
		int n = Math.min(array1.length, array2.length);
		int res = 0;
		for (int i = 0; i < n; i++) {
			res += (array1[i] * array2[i]);
		}
		return res;
	}

	public static void main(String[] args) {
		int[] array1 = { 1, 2 };
		int[] array2 = { 2, 3 };
		int result = dotProduct(array1, array2);

		if (result == 8) {
			System.out.println("Passed.");
		} else {
			System.out.println("Failed.");
		}
	}
}
