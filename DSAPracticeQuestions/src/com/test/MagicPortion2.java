package com.test;

public class MagicPortion2 {

	public static int minimalSteps(String s) {
		int n = s.length();
		int[] dp = new int[n + 1];
		dp[0] = 0;

		for (int i = 1; i <= n; i++) {
			dp[i] = dp[i - 1] + 1; // add next char normally

			String curr = s.substring(0, i);
			int[] lps = buildLPS(curr);
			int len = lps[i - 1];

			if (len > 0 && i % (i - len) == 0) {
				int cycleLen = i - len;
				int repeatCount = i / cycleLen;

				// Apply compression only if repeated >=2 and encoding gives shorter string
				int encodedLen = dp[cycleLen] + 1; // add '*' after the first pattern
				if (repeatCount >= 2 && encodedLen < i && encodedLen < dp[i]) {
					dp[i] = encodedLen;
				}
			}
		}
		System.out.println(dp[n]);
		return dp[n];
	}

	private static int[] buildLPS(String s) {
		int n = s.length();
		int[] lps = new int[n];
		int len = 0;
		for (int i = 1; i < n;) {
			if (s.charAt(i) == s.charAt(len)) {
				lps[i++] = ++len;
			} else if (len > 0) {
				len = lps[len - 1];
			} else {
				lps[i++] = 0;
			}
		}
		return lps;
	}

	public static void main(String[] args) {
		if (minimalSteps("ABABCABABCE") == 6 && minimalSteps("ABCDABCE") == 8 && minimalSteps("ABCABCE") == 5
				&& minimalSteps("AAA") == 3 && minimalSteps("AAAA") == 3 && minimalSteps("BBB") == 3
				&& minimalSteps("AAAAAA") == 4) {

			System.out.println();
			System.out.println("Pass");
		} else {
			System.out.println();
			System.out.println("Fail");
		}
	}

}
