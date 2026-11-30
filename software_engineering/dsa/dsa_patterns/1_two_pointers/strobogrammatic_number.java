import java.util.HashMap;
import java.util.Map;

public class strobogrammatic_number {
    public static void main(String[] args) {
        String s1 = "198861";
        String s2 = "198891";
        String s3 = "19261";
        // 2, 3, 4, 5, 7 is not a strobogrammatic number
        // 0 - 0
        // 1 - 1
        // 6 - 9
        // 8 - 8
        // 9 - 6
        Map<Character, Character> map = new HashMap<>();
        map.put('0', '0');
        map.put('1', '1');
        map.put('6', '9');
        map.put('8', '8');
        map.put('9', '6');

        System.out.println(isStrobogrammaticNumber(map, s1));
        System.out.println(isStrobogrammaticNumber(map, s2));
        System.out.println(isStrobogrammaticNumber(map, s3));
    }

    private static boolean isStrobogrammaticNumber(Map<Character, Character> map, String s) {
        int i = 0;
        int j = s.length() - 1;

        while (i <= j) {
            char l = s.charAt(i);
            char r = s.charAt(j);

            if (map.containsKey(l)) {
                if (map.get(l) != r) {
                    return false;
                } else {
                    i++;
                    j--;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
