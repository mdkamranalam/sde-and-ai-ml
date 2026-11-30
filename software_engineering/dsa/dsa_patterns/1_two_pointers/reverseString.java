public class reverseString {
    public static void main(String[] args) {
        char[] s = {'h','e','l','l','o'};
        System.out.println(s);
        reverseStr(s);
        System.out.println(s);
    }

    // Two pointers method
    // private static void reverseStr(char[] s) {
    //     int left = 0;
    //     int right = s.length - 1;
    //     while (left < right) {
    //         char temp = s[left];
    //         s[left] = s[right];
    //         s[right] = temp;
    //         left++;
    //         right--;
    //     }
    // }

    // Without two pointers
    private static void reverseStr(char[] s) {
        int n = s.length - 1;
        for (int i = 0; i < n/2; i++) {
            char temp = s[i];
            s[i] = s[n - i];
            s[n - i] = temp;
        }
    }
}
