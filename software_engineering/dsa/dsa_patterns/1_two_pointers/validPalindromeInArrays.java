public class validPalindromeInArrays {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 1};

        if (checkPalindrome(arr))
            System.out.println("True");
        else
            System.out.println("False");
    }

    private static boolean checkPalindrome(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            if (arr[left] != arr[right]) {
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
