package day1;

public class LargestElement {

	public static void main(String[] args) {

		int nums[] = { 1, 4, 6, 2, 5, 3, 0, 9 };

		System.out.println("Largest element of the array is " + largestElement(nums));
	}

	static int largestElement(int[] a) {

		if (a == null || a.length == 0) {
			throw new IllegalArgumentException("Array is null or empty");
		}

		if (a.length == 1) {
			return a[0];
		}

		int largest = a[0];

		for (int i = 1; i < a.length; i++) {
			if (a[i] > largest) {
				largest = a[i];
			}
		}
		return largest;
	}

}
