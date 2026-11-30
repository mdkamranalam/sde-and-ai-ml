import java.util.Arrays;

public class mergeTwoArrays {
    public static void main(String[] args) {
        int[] arr1 = { 1, 4, 3, 2, 9 };
        int[] arr2 = { 9, 7, 6, 2, 0, 8 };

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        System.out.println(Arrays.toString(merge(arr1, arr2)));
    }

    private static int[] merge(int[] arr1, int[] arr2) {
        int[] combine = new int[arr1.length + arr2.length];
        int left = 0;
        int right = 0;
        int k = 0;

        while (left < arr1.length && right < arr2.length) {
            if (arr1[left] <= arr2[right]) {
                combine[k++] = arr1[left++];
            } else {
                combine[k++] = arr2[right++];
            }
        }

        while (left < arr1.length) {
            combine[k++] = arr1[left++];
        }

        while (right < arr2.length) {
            combine[k++] = arr2[right++];
        }

        return combine;
    }
}

// Time Complexity: O(m + n)
// Space Complexity: O(1)