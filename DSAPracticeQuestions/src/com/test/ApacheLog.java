package com.test;

import java.util.HashMap;
import java.util.Map;

public class ApacheLog {

	/**
	 * Given a log file, return IP address(es) which accesses the site most often.
	 */

	public static String findTopIpaddress(String[] lines) {
		Map<String, Integer> map = new HashMap<>();
		for (int i = 0; i < lines.length; i++) {
			map.put(lines[i].split("-")[0], map.getOrDefault(lines[i].split("-")[0], 0) + 1);
		}
		int t = 0;
		String mostOftenIpAddress = "";
		for (Map.Entry<String, Integer> iMap : map.entrySet()) {
			if (iMap.getValue() > t) {
				t = iMap.getValue();
				mostOftenIpAddress = iMap.getKey();
			}
		}
		return mostOftenIpAddress.trim();
	}

	public static void main(String[] args) {

		String lines[] = new String[] { "10.0.0.1 - log entry 1 11", "10.0.0.1 - log entry 2 213",
				"10.0.0.2 - log entry 133132" };
		String result = findTopIpaddress(lines);

		if (result.equals("10.0.0.1")) {
			System.out.println("Test passed");

		} else {
			System.out.println("Test failed");

		}

	}
}
