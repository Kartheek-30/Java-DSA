package day2;

public class CheckArraySorted {

	public static void main(String[] args) {
		int[] a = { 4, 3, 5, 2, 1 };
		System.out.println(checkArraySorted(a));

	}

	static boolean checkArraySorted(int[] a) {
		if (a == null) {
			throw new IllegalArgumentException("Array cannot be empty");
		}

		if (a.length <= 1) {
			return true;
		}

		boolean isAscending = true;
		boolean isDescending = true;

		for (int i = 1; i < a.length; i++) {
			if (a[i - 1] > a[i]) {
				isAscending = false;
			} else if (a[i - 1] < a[i]) {
				isDescending = false;
			}

			if (!isAscending && !isDescending) {
				return false;
			}
		}
		return isAscending || isDescending;
	}

}
