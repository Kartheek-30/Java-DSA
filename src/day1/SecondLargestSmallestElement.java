package day1;

import java.util.Arrays;

public class SecondLargestSmallestElement {

	public static void main(String[] args) {
		int[] a = { 5, 4, 5, 3, 5 };

		System.out.println("Second Largest and Smallest elements of given array are: "
				+ Arrays.toString(secondLargestSmallest(a)));
	}

	static int[] secondLargestSmallest(int[] a) {

		return new int[] { secondSmallest(a), secondLargest(a) };

	}

	static int secondLargest(int[] a) {
		if (a == null || a.length < 2) {
			throw new IllegalArgumentException("Array should contain atleast 2 elements");
		}

		int largest = a[0];
		Integer secLargest = null;

		for (int i = 1; i < a.length; i++) {
			if (a[i] > largest) {
				secLargest = largest;
				largest = a[i];
			} else if (a[i] < largest && (secLargest == null || a[i] > secLargest)) {
				secLargest = a[i];
			}
		}

		if (secLargest == null) {
			throw new IllegalArgumentException("There is no second distinct largest element");
		}

		return secLargest;
	}

	static int secondSmallest(int[] a) {
		if (a == null || a.length < 2) {
			throw new IllegalArgumentException("Array must contain 2 elements");
		}

		int smallest = a[0];
		Integer secSmallest = null;

		for (int i = 1; i < a.length; i++) {
			if (a[i] < smallest) {
				secSmallest = smallest;
				smallest = a[i];
			} else if (a[i] > smallest && (secSmallest == null || a[i] < secSmallest)) {
				secSmallest = a[i];
			}
		}

		if (secSmallest == null) {
			throw new IllegalArgumentException("There is no distinct seconf smallest value");
		}

		return secSmallest;
	}

}
