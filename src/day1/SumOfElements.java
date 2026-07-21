package day1;

public class SumOfElements {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };

		System.out.println("Sum of elements of given array is: " + sumOfElements(a));
	}

	static int sumOfElements(int[] a) {
		if (a == null || a.length == 0) {
			throw new IllegalArgumentException("Array is null/empty");
		}

		int res = 0;

		for (int num : a) {
			res = res + num;
		}

		return res;
	}

}
