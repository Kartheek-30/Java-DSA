package day4;

public class SecondLargestElementInArray {

	public static void main(String[] args) {
		int[] a = { 12, 12, 12, 12, 12, 12 };
		System.out.println(secondLargestElement(a));

	}

	static int secondLargestElement(int[] a) {
		if (a == null) {
			throw new IllegalArgumentException("Array mush contain elements");
		}

		if (a.length <= 1) {
			return -1;
		}
		int largest = a[0];
		int secLargest = -1;

		for (int i = 1; i < a.length; i++) {
			if (a[i] > largest) {
				secLargest = largest;
				largest = a[i];
			} else if (a[i] < largest && a[i] > secLargest) {
				secLargest = a[i];
			}
		}
		return secLargest;
	}

}
