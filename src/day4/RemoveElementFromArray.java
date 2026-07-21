package day4;

public class RemoveElementFromArray {

	// Array is unsorted.
	// We need to remove an element called val from the given array.
	// Return the remaining k elements after removing the val from the array.

	public static void main(String[] args) {
		int[] a = { 3, 2, 2, 3 };
		int val = 2;

		System.out.println(removeElement(a, val));
	}

	static int removeElement(int[] a, int val) {
		if (a == null) {
			throw new IllegalArgumentException("Array must contain elements");
		}

		if (a.length == 0) {
			return 0;
		}

		// left --> Represents the position where next valid element to be placed.
		// right -> Represents the current element to be examined.

		// start the loop from 0, since we can have the given invalid element at 0th
		// index as well.

		int left = 0;
		for (int right = 0; right < a.length; right++) {
			if (a[right] != val) {
				a[left] = a[right];
				left++;
			}
		}
		return left;
	}

}
