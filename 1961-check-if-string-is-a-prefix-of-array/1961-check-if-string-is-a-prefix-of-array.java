class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int k = 0;
        int m = s.length();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < words[i].length(); j++) {

                if (k >= m || s.charAt(k) != words[i].charAt(j)) {
                    return false;
                }

                k++;
            }

            // All characters matched
            if (k == m) {
                return true;
            }
        }

        return false;
    }
}