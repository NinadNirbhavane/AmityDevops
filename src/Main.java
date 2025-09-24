
public class Main {


	 public static boolean isPalindrome(String str) {
	        // Convert to lowercase to handle case-insensitivity (optional)
	        String cleanedStr = str.toLowerCase();
	        StringBuilder reversedStr = new StringBuilder(cleanedStr).reverse();
	        return cleanedStr.equals(reversedStr.toString());
	    }

	    public static void main(String[] args) {
	        String test1 = "Madam";
	        String test2 = "hello";
	        String test3 = "A man, a plan, a canal: Panama"; // Requires more cleaning

	        System.out.println(test1 + " is a palindrome: " + isPalindrome(test1)); // true
	        System.out.println(test2 + " is a palindrome: " + isPalindrome(test2)); // false
	    }
}