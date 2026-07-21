package day4;

import java.util.Arrays;

public class TwoSum2 {

	// Array is sorted.
	// Array will contain the one valid target/answer.
	// Two pointer approach - Each pointer from each side.

	// Add the elements from each pointer and compare with target, if less than
	// target -> increase left, if greater than target -> decrease right, if equals
	// target return indices by adding 1 (1's indices format)

	public static void main(String[] args) {
		int[] a = { 2, 5, 7, 11, 12, 19 };
		int target = 9;

		System.out.println(Arrays.toString(twoSum2(a, target)));
	}

	static int[] twoSum2(int[] a, int target) {
		int left = 0;
		int right = a.length - 1;

		while (left < right) {
			int sum = a[left] + a[right];

			if (sum == target) {
				return new int[] { left + 1, right + 1 };
			} else if (sum < target) {
				left++;
			} else {
				right--;
			}
		}

		return new int[] { -1, -1 };
	}

}
