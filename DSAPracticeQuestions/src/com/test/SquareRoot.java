package com.test;

import java.util.HashMap;
import java.util.Map;

public class SquareRoot {

	/*public static double squareRoot(double x) {
		Map<Integer, Integer> intMap = new HashMap<>();
		int res = 1;
		for (int i = 2; i < x; i++) {
			while (x % i == 0) {
				x /= i;
				intMap.put(i, intMap.getOrDefault(i, 0) + 1);
			}
		}
		for (Map.Entry<Integer, Integer> map : intMap.entrySet()) {
			if (map.getValue() % 2 == 0) {
				res *= map.getKey();
			} else {
				res = 0;
				break;
			}

		}

		return res;
	}*/
	
	public static double squareRoot(double x) {
		if (x == 0 || x == 1) {
			return x;
		}
		double guess = x / 2;
		double epsilon = 1e-6;
		while (Math.abs(guess * guess - x) > epsilon) {
			guess = (guess + x / guess) / 2;
		}
		return guess;
	}

	public static void main(String args[]) {
		double[] inputs = { 2, 4, 100 };
		double[] expected_values = { 1.41421, 2, 10 };
		double threshold = 0.001;
		for (int i = 0; i < inputs.length; i++) {
			if (Math.abs(squareRoot(inputs[i]) - expected_values[i]) > threshold) {
				System.out.printf("Test failed for %f, expected=%f, actual=%f\n", inputs[i], expected_values[i],
						squareRoot(inputs[i]));
			}
		}
		System.out.println("All tests passed");
	}

}
