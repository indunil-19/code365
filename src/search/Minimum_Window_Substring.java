package search;

public class Minimum_Window_Substring {
    public static String minWindow(String s, String t) {
        int[] map = new int[128]; // Frequency map for characters in t
        for (char c : t.toCharArray()) {
            map[c]++;
        }

        int counter = t.length(); // Number of characters to match
        int begin = 0, end = 0; // Two pointers
        int minLen = Integer.MAX_VALUE; // Length of minimum window
        int head = 0; // Start index of minimum window

        while (end < s.length()) {
            // Expand window
            if (map[s.charAt(end)]-- > 0) {
                counter--; // Found a required character
            }
            end++;

            // Shrink window when valid
            while (counter == 0) { // All characters in t are matched
                if (end - begin < minLen) {
                    minLen = end - begin;
                    head = begin;
                }
                // Shrink from start
                if (map[s.charAt(begin)]++ == 0) {
                    counter++; // Make window invalid
                }
                begin++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(head, head + minLen);
    }

    public static void main(String[] args) {
        String s = "ADOBECODEBANC";
        String t = "ABC";
        minWindow(s, t);

//        Set<String> stringSet = new HashSet<>(Arrays.asList("dd","dd"));

    }

}
