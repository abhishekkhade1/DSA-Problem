
import java.util.*;

class Solution {

    private String s1, s2;
    private Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        // Parse numbers from s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            while (i < s1.length() && Character.isDigit(s1.charAt(i))) {
                num = num * 10 + s1.charAt(i) - '0';
                i++;

                if (dfs(i, j, diff + num)) {
                    return true;
                }
            }

            return false;
        }

        // Parse numbers from s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            while (j < s2.length() && Character.isDigit(s2.charAt(j))) {
                num = num * 10 + s2.charAt(j) - '0';
                j++;

                if (dfs(i, j, diff - num)) {
                    return true;
                }
            }

            return false;
        }

        // s1 has extra wildcard characters
        if (diff > 0) {
            return j < s2.length() &&
                   dfs(i, j + 1, diff - 1);
        }

        // s2 has extra wildcard characters
        if (diff < 0) {
            return i < s1.length() &&
                   dfs(i + 1, j, diff + 1);
        }

        // Match characters
        return i < s1.length()
                && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && dfs(i + 1, j + 1, 0);
    }
}
