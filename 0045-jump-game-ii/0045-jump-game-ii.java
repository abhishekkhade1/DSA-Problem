
class Solution {
    public int jump(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);

        return helper(nums, 0, dp);
    }

    public int helper(int[] nums, int pos, int[] dp) {

        if (pos >= nums.length - 1) return 0;

        if (dp[pos] != -1) return dp[pos];

        int count = Integer.MAX_VALUE;

        for (int i = 1; i <= nums[pos]; i++) {

            if (pos + i < nums.length) {

                int jumps = helper(nums, pos + i, dp);

                if (jumps != Integer.MAX_VALUE) {
                    count = Math.min(count, jumps + 1);
                }
            }
        }

        return dp[pos] = count;
    }
}
