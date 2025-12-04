package com.test;

public class Power {

	public static void main(String[] args) {
		if (doTestsPass())
			System.out.println("All Tests Pass");
		else
			System.out.println("There are test failures");

	}

	public static boolean doTestsPass() {
		double base[] = { 2, 2, 2, 0, 5, 6 };
		int exponent[] = { 4, -3, 20, 10, 0, 1 };
		boolean doTestsPass = true;
		for (int i = 0; i < base.length; i++) {
			double expected_result = Math.pow(base[i], exponent[i]);
			double actual_result = power(base[i], exponent[i]);
			boolean currentResult = Math.abs(actual_result-expected_result)<0.0001;
			System.out.println(actual_result);
			System.out.println(expected_result);
			doTestsPass = doTestsPass && currentResult;
		}
		return doTestsPass;
	}

	public static double power(double base, int exp) {
		if (base == 0) {
			return 0;
		} else if (exp == 0) {
			return 1;
		} else if (exp == 1) {
			return base;
		}
		int posExp = exp < 0 ? exp * -1 : exp;
		double result = posExp % 2 == 0 ? power(base * base, posExp / 2) : base * power(base * base, (posExp - 1) / 2);
		return exp < 0 ? 1 / result : result;
	}

}

/**
 * base = 2, exp=8 power(2*2, 8/2) = power (4*4, 4/2) = power(16*16 , 2/2) = 256
 * 
 * 2^4 =
 * 
 * power(2*2, 4/2) = power(4*4,2/2) = power(16,1) = 16
 * 
 * 2*(power(2*2, 1)=4,1)=8
 */
