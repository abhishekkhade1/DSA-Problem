class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int i = 0; // matched with no replacement
        int j = 0; // matched with at most one replacement

        for (int k = 0; k < t.length() && j < n; k++) {
            char c = t.charAt(k);

            // Extend the match that may already have used the replacement
            if (s.charAt(j) == c) {
                j++;
            }

            // Or spend the replacement on the current character
            j = Math.max(j, i + 1);

            // Extend the exact match
            if (i < n && s.charAt(i) == c) {
                i++;
            }
        }

        return j >= n;
    }
}