
public class LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        // Take the first string as base
        String word = strs[0];

        // Compare prefix with each string
        for (int i = 1; i < strs.length; i++) {
            while (strs[i].indexOf(word) != 0) {
                // Shrink prefix until it matches
                word = word.substring(0, word.length() - 1);
                if (word.isEmpty()) {
                    return "";
                }
            }
        }
        return word;
    }
    public static void main(String[] args) {
        LongestCommonPrefix lcp = new LongestCommonPrefix();
        String[] strs1 = {"flower","flow","flight"};
        String[] strs2 = {"dog","racecar","car"};

        System.out.println(lcp.longestCommonPrefix(strs1)); // Output: "fl"
        System.out.println(lcp.longestCommonPrefix(strs2)); // Output: ""
    }
}
