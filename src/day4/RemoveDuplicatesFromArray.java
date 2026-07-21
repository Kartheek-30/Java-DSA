package day4;

import java.util.Arrays;

public class RemoveDuplicatesFromArray {

	// Array is sorted.
	// Place the unique elements in place and no need to worry on the remaining
	// elements values.

	public static void main(String[] args) {
		int[] a = { 1, 1, 2, 2, 2, 3, 4, 4, 6 };

		removeDuplicates(a);
		System.out.println(Arrays.toString(a));

	}

	static void removeDuplicates(int[] a) {
		if (a == null || a.length <= 1) {
			return;
		}

		// left --> Represents the next position where the unique element should be
		// placed.
		// right --> Represents the current element being examined

		// We can start the loop/index from 1, since we know that the array is already
		// sorted and the 1st element will be unique.

		int left = 1;
		for (int right = 1; right < a.length; right++) {
			if (a[right] != a[left - 1]) {
				a[left] = a[right];
				left++;
			}
		}
	}

}
