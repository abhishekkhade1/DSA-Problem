class Solution {
    public long continuousSubarrays(int[] nums) {

        int n = nums.length;

        Deque<Integer> minDq = new ArrayDeque<>();
        Deque<Integer> maxDq = new ArrayDeque<>();

        int left = 0;
        long ans = 0;

        for (int right = 0; right < n; right++) {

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


            while (nums[maxDq.peekFirst()] - nums[minDq.peekFirst()] > 2) {

                if (maxDq.peekFirst() == left) {
                    maxDq.pollFirst();
                }

                if (minDq.peekFirst() == left) {
                    minDq.pollFirst();
                }

                left++;
            }

            ans += right - left + 1;
        }

        return ans;
    }
}