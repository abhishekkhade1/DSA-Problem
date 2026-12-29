
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        // Build prerequisite masks
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        int total = 1 << n;

        long[] dp = new long[total];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Current position (1-indexed)
            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Skip already selected nodes
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check if all prerequisites are satisfied
                if ((mask & pre[i]) != pre[i]) {
                    continue;
                }

                int newMask = mask | (1 << i);

                long profit = dp[mask] + (long) score[i] * pos;

                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        return (int) dp[total - 1];
    }
}
