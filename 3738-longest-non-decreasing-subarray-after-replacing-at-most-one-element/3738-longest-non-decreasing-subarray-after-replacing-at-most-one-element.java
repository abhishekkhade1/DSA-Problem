
class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Build prefix DP
        // left[i] = longest non-decreasing subarray
        // ending at index i

        left[0] = 1;

        for (int i = 1; i < n; i++) {

            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Step 2: Build suffix DP
        // right[i] = longest non-decreasing subarray
        // starting at index i

        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Step 3: Maximum without replacement
        int ans = 1;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
        }

        // Step 4: Try replacing each index
        for (int i = 0; i < n; i++) {

            int l = (i > 0) ? left[i - 1] : 0;
            int r = (i < n - 1) ? right[i + 1] : 0;

            // Replace current element and extend
            // either left or right side
            int candidate = Math.max(l, r) + 1;

            ans = Math.max(ans, candidate);

            // Check whether both sides can be merged
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                candidate = l + r + 1;

                ans = Math.max(ans, candidate);
            }
        }

        return ans;
    }
}
