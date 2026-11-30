public class validWordAbbreviation {
    public static void main(String[] args) {
        String word = "internationalization";
        String abbr = "i18n";
        System.out.println(isValid(word, abbr));
    }

    private static boolean isValid(String word, String abbr) {
        int i = 0;
        int j = 0;
        while (i < word.length() && j < abbr.length()) {
            char wordChar = word.charAt(i);
            char abbrChar = abbr.charAt(j);
            if (Character.isDigit(abbrChar)) {
                if (abbrChar == '0') {
                    return false;
                }

                int curr = 0;
                while (j < abbr.length() && Character.isDigit(abbr.charAt(j))) {
                    curr = curr * 10 + (abbr.charAt(j) - '0');
                    j++;
                }

                i += curr;
            } else {
                if (wordChar != abbrChar) {
                    return false;
                }
                i++;
                j++;
            }
        }
        return i == word.length() && j == abbr.length();
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)