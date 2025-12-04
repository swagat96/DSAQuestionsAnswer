package com.test;

public class IntFromString {

	public static int atoi(String str) {
		int result = 0;
		int strLength = str.length();
		String res = "";
		for (int i = 0; i < strLength; i++) {
			if (str.charAt(i) == '-') {
				res = res + String.valueOf(str.charAt(i));
			}
			if (str.charAt(i) > '0' && str.charAt(i) < '9') {
				res = res + String.valueOf(str.charAt(i));
			}
		}
		if (res.length() > 0) {
			result = Integer.valueOf(res);
		} else {
			result = 0;
		}
		return result;
	}

	public static boolean pass() {
		boolean result = true;
		result = result && atoi("0") == 0;
		result = result && atoi("1") == 1;
		result = result && atoi("123") == 123;
		result = result && atoi("-1") == -1;
		result = result && atoi("-123") == -123;
		result = result && atoi("123a") == 123;
		result = result && atoi("a") == 0;

		String intMax = String.valueOf(Integer.MAX_VALUE);
		result = result && atoi(intMax) == Integer.MAX_VALUE;

		String intMin = String.valueOf(Integer.MIN_VALUE);
		result = result && atoi(intMin) == Integer.MIN_VALUE;

		return result;
	}

	public static void main(String[] args) {
		if (pass()) {
			System.out.println("Pass");
		} else {
			System.out.println("Some fail");
		}
	}

}
