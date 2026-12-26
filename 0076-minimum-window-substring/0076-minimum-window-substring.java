public class Solution {
    public String minWindow(String s, String t) {
        if (s.length() == 0 || t.length() == 0) return "";

        // Frequency map for characters in t
        int[] map = new int[128];
        for (char c : t.toCharArray()) map[c]++;

        int left = 0, right = 0;       // Window pointers
        int count = t.length();        // Number of chars we still need
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        while (right < s.length()) {
            char r = s.charAt(right);

            // If this char is needed, decrease count
            if (map[r] > 0) count--;
            map[r]--;
            right++;

            // When we have a valid window
            while (count == 0) {
                if (right - left < minLen) {
                    minLen = right - left;
                    start = left;
                }

                char l = s.charAt(left);
                map[l]++;
                if (map[l] > 0) count++;  // We removed a needed char
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}
