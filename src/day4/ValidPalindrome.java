package day4;

public class ValidPalindrome {

	public static void main(String[] args) {
		int len = args.length;

		String s = "madam";
		System.out.println(isPalindrome(s));
	}

	static boolean isPalindrome(String s) {
		int left = 0;
		int right = s.length() - 1;

		while (left < right) {
			if (s.charAt(left) != s.charAt(right)) {
				return false;
			}
			left++;
			right--;
		}
		return true;
	}

}
