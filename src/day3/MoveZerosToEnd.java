package day3;

import java.util.Arrays;

public class MoveZerosToEnd {

	public static void main(String[] args) {
		int[] a = { 0, 1, 0, 5, 0, 2, 0, 3, 12, 0 };

		moveZeros(a);
		System.out.println(Arrays.toString(a));
	}

	static void moveZeros(int[] a) {
		if (a == null || a.length <= 1) {
			return;
		}

		// left --> Represents the next position where the non-zero element should be
		// placed.
		// right --> Represents the current element which is being examined.

		int left = 0;
		for (int right = 0; right < a.length; right++) {
			if (a[right] != 0) {
				if (left != right) {
					swap(a, left, right);
				}
				left++;
			}
		}
	}

	private static void swap(int[] a, int left, int right) {
		int temp = a[left];
		a[left] = a[right];
		a[right] = temp;
	}

}
