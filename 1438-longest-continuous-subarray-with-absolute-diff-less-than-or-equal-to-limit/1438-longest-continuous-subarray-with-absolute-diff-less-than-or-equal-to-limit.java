class Solution {
    public int longestSubarray(int[] nums, int limit) {

        int n = nums.length;

        Deque<Integer> minDq = new ArrayDeque<>();
        Deque<Integer> maxDq = new ArrayDeque<>();

        int left = 0;
        long ans = 0;

        for (int right = 0; right < n; right++) {
            int currAns = 0;

            // Maintain minDq
            while (!minDq.isEmpty() &&
                   nums[minDq.peekLast()] > nums[right]) {
                minDq.pollLast();
            }
            minDq.offerLast(right);

            // Maintain maxDq
            while (!maxDq.isEmpty() &&
                   nums[maxDq.peekLast()] < nums[right]) {
                maxDq.pollLast();
            }
            maxDq.offerLast(right);


            while ( !maxDq.isEmpty() && nums[maxDq.peekFirst()] - nums[minDq.peekFirst()] > limit) {

                if (maxDq.peekFirst() == left) {
                    maxDq.pollFirst();
                }

                if (minDq.peekFirst() == left) {
                    minDq.pollFirst();
                }

                left++;
            }

            currAns += right - left + 1;
            ans = Math.max(currAns, ans);
        }

        return (int)ans;
    }
}
