package day5;

public class ValidPalindrome2 {

	public static void main(String[] args) {

		String s = "A man, a plan, a canal: Panama!";
		System.out.println(isPalindrome(s));

	}

	static boolean isPalindrome(String s) {

		// Don't create a char array, It'll create a O(N) space, Instead use the
		// s.charAt(index) to track the chars

		int left = 0;
		int right = s.length() - 1;

		while (left < right) {
			while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
				left++;
			}

			while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
				right--;
			}

			if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
				return false;
			}

			left++;
			right--;
		}
		return true;
	}

}
