public class FindTheDuplicateNumber {
    public static void main(String[] args) {
        int[] nums = { 1, 3, 4, 2, 3 };
        System.out.println(findDuplicate(nums));
    }

    private static int findDuplicate(int[] nums) {
        int slow = 0;
        int fast = 0;
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];

            if (slow == fast) {
                break;
            }
        } while (slow != fast);

        int n1 = 0;
        int n2 = slow;

        while (n1 != n2) {
            n1 = nums[n1];
            n2 = nums[n2];
        }

        return n1;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
