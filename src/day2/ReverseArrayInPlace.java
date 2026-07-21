package day2;

import java.util.Arrays;

public class ReverseArrayInPlace {

	public static void main(String[] args) {

		int[] a = { 1, 2, 3, 4, 5, 6 };
		System.out.println(Arrays.toString(reverseArray(a)));
	}

	static int[] reverseArray(int[] a) {
		if (a == null || a.length <= 1) {
			return a;
		}

		int i = 0;
		int j = a.length - 1;

		while (i < j) {
			int temp = a[i];
			a[i] = a[j];
			a[j] = temp;

			i++;
			j--;
		}

		return a;
	}

}
