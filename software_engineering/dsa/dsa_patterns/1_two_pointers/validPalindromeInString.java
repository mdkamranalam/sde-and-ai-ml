public class validPalindromeInString {
    public static void main(String[] args) {
        String str = "level";

        if (checkPalindrome(str))
            System.out.println("True");
        else
            System.out.println("False");
    }

    private static boolean checkPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
