package com.test;

public class StaircaseProblem {
	public static Integer countSteps(Integer n) {
		if (n < 0) {
			return 0;
		}

		int[] dp = new int[n + 1];

		dp[0] = 1;
		if (n >= 1) {
			dp[1] = 1;
		}

		if (n >= 2) {
			dp[2] = 2;
		}

		for (int i = 3; i <= n; i++) {
			dp[i] = dp[i - 1] + dp[i - 2] + dp[i - 3]; // dp[3]=4, dp[4]=4+2+1
		}

		return dp[n];
	}

	public static boolean doTestsPass() {
		return countSteps(3) == 4 && countSteps(4) == 7;
	}

	public static void main(String[] args) {
		if (doTestsPass()) {
			System.out.println("All tests pass");
		} else {
			System.out.println("Tests fail.");
		}

		for (Integer n = 1; n <= 5; n++) {
			Integer numberOfCombinations = countSteps(n);
			System.out.println(n + " steps => " + numberOfCombinations);
		}
	}

}
