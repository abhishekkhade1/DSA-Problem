class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Set<String> set = new HashSet<>();

        // Store replacement pairs
        for (char[] mapping : mappings) {
            set.add("" + mapping[0] + mapping[1]);
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible substring
        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                // Characters already match
                if (original == target) {
                    continue;
                }

                // Check if replacement is allowed
                String key = "" + original + target;

                if (!set.contains(key)) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
        