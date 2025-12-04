package com.test;

import java.util.HashMap;
import java.util.Map;

public class BestAverage {

	public static Integer bestAvgGrade(String[][] scores) {
		Map<String, Integer> map = new HashMap<>();
		Map<String, Integer> scoreMap = new HashMap<>();

		for (int i = 0; i < scores.length; i++) {
			map.put(String.valueOf(scores[i][0]), map.getOrDefault(scores[i][0], 0) + 1);
			scoreMap.put(String.valueOf(scores[i][0]),
					scoreMap.getOrDefault(scores[i][0], 0) + Integer.valueOf(scores[i][1]));
		}

		int avgScore = 0;
		for (Map.Entry<String, Integer> m : map.entrySet()) {
			int avg = scoreMap.get(m.getKey()) / map.get(m.getKey());
			if (avg > avgScore) {
				avgScore = avg;
			}
		}
		return avgScore;
	}

	public static boolean pass() {
		String[][] s1 = { { "Rohan", "84" }, { "Sachin", "102" }, { "Ishan", "55" }, { "Sachin", "18" } };

		return bestAvgGrade(s1) == 84;
	}

	public static void main(String[] args) {
		if (pass()) {
			System.out.println("Pass");
		} else {
			System.out.println("Some Fail");
		}
	}

}
