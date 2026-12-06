public class CircularArrayLoop {
    public static void main(String[] args) {
        int[] nums = new int[] { 2, -1, 1, 2, 2 };
        System.out.println(circularArrayLoop(nums));
    }

    private static boolean circularArrayLoop(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; ++i) {
            if (nums[i] == 0) {
                continue;
            }

            boolean isForward = nums[i] > 0;
            int slow = i;
            int fast = i;

            while (true) {
                slow = getNext(nums, slow, isForward);
                if (slow == -1)
                    break;

                fast = getNext(nums, fast, isForward);
                if (fast == -1)
                    break;

                fast = getNext(nums, fast, isForward);
                if (fast == -1)
                    break;

                if (slow == fast) {
                    return true;
                }
            }

            int j = i;
            while (nums[j] != 0 && (nums[j] > 0) == isForward) {
                int nextIdx = next(nums,j);
                nums[j] = 0;
                j = nextIdx;
            }
        }
        return false;
    }

    private static int getNext(int[] nums, int curr, boolean isForward) {
        if (nums[curr] == 0 || (nums[curr] > 0) != isForward) {
            return -1;
        }
        int nextIdx = next(nums, curr);
        if (nextIdx == curr) {
            return -1;
        }
        return nextIdx;
    }

    private static int next(int[] nums, int i) {
        int n = nums.length;
        return (i + nums[i] % n + n) % n;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)