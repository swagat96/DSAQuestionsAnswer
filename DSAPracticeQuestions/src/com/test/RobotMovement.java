package com.test;

import java.util.Arrays;

/**
 * x coordinate: left/right movement 
 * y coordinate: up/down movement
 */
public class RobotMovement {
	public static Integer[] walk(String path) {
		int x = 0, y = 0;
		for (int i = 0; i < path.length(); i++) {
			if (path.charAt(i) == 'U') {
				y++;
			} else if ((path.charAt(i) == 'D')) {
				y--;
			} else if ((path.charAt(i) == 'R')) {
				x++;
			} else if ((path.charAt(i) == 'L')) {
				x--;
			}
		}
		return new Integer[] { x, y };
	}

	public static boolean isEqual(Integer[] a, Integer[] b) {
		return Arrays.equals(a, b);
	}

	public static boolean pass() {
		boolean res = true;

		{
			String test = "UUU";
			Integer[] result = walk(test);
			res &= isEqual(result, new Integer[] { 0, 3 });
		}

		{
			String test = "ULDR";
			Integer[] result = walk(test);
			res &= isEqual(result, new Integer[] { 0, 0 });
		}

		{
			String test = "ULLLDUDUURLRLR";
			Integer[] result = walk(test);
			res &= isEqual(result, new Integer[] { -2, 2 });
		}

		{
			String test = "UP LEFT 2xDOWN DOWN RIGHT RIGHT UP UP";
			Integer[] result = walk(test);
			res &= isEqual(result, new Integer[] { 1, 1 });
		}

		return res;
	}

	public static void main(String[] args) {
		if (pass()) {
			System.out.println("Pass");
		} else {
			System.out.println("Test failures");
		}
	}
}
