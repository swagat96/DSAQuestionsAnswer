package com.test.mock;

/* Problem Name is &&& Snowpack &&& PLEASE DO NOT REMOVE THIS LINE. *//*
** Instructions to candidate.
**  1) Given an array of non-negative integers representing the elevations
**     from the vertical cross section of a range of hills, determine how
**     many units of snow could be captured between the hills. 
**
**     See the example array and elevation map below.
**                                 ___
**             ___                |   |        ___
**            |   |        ___    |   |___    |   |
**         ___|   |    ___|   |   |   |   |   |   |
**     ___|___|___|___|___|___|___|___|___|___|___|___
**     {0,  1,  3,  0,  1,  2,  0,  4,  2,  0,  3,  0}
**                                 ___
**             ___                |   |        ___
**            |   | *   *  _*_  * |   |_*_  * |   |
**         ___|   | *  _*_|   | * |   |   | * |   |
**     ___|___|___|_*_|___|___|_*_|___|___|_*_|___|___
**     {0,  1,  3,  0,  1,  2,  0,  4,  2,  0,  3,  0}
**
**     Solution: In this example 13 units of snow (*) could be captured.
**  
**  2) Consider adding some additional tests in doTestsPass().
**  3) Implement computeSnowpack() correctly.
*/

class Solution2 {
	
	/*
	 ** Find the amount of snow that could be captured.
	 */
	public static Integer computeSnowpack(Integer[] arr) {
		// Todo: Implement computeSnowpackreturn 0;
		int left = 0, right = arr.length - 1;
		int leftMax = 0, rightMax = 0;
		int total = 0;
		while (left < right) {
			if (arr[left] <= arr[right]) {
				if (arr[left] >= leftMax) {
					leftMax = arr[left];
				} else {
					total = total + leftMax - arr[left];
				}
				left++;
			} else {
				if (arr[right] >= rightMax) {
					rightMax = arr[right];
				} else {
					total = total + rightMax - arr[right];
				}
				right--;
			}
		}
		return total;
	}

	/*
	 ** Returns true if the tests pass. Otherwise, returns false;
	 */
	public static boolean doTestsPass() {
		boolean result = true;
		result &= computeSnowpack(new Integer[] { 0, 1, 3, 0, 1, 2, 0, 4, 2, 0, 3, 0 }) == 13;
		return result;
	}

	/*
	 ** Execution entry point.
	 */
	public static void main(String[] args) {
		if (doTestsPass()) {
			System.out.println("All tests pass");
		} else {
			System.out.println("Tests fail.");
		}
	}
}