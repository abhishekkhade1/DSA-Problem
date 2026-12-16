class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int n = nums.length;

        // Build first window
        for (int i = 0; i < k; i++) {
            while (!dq.isEmpty() && dq.peekLast() < nums[i]) {
                dq.pollLast();
            }
            dq.offerLast(nums[i]);
        }

        int[] result = new int[n - k + 1];
        int idx = 0;

        // Slide window
        for (int i = 0; i + k < n; i++) {

            result[idx++] = dq.peekFirst();

            int popEle = nums[i];
            int addEle = nums[i + k];

            if (dq.peekFirst() == popEle) {
                dq.pollFirst();
            }

            while (!dq.isEmpty() && dq.peekLast() < addEle) {
                dq.pollLast();
            }

            dq.offerLast(addEle);
        }

        result[idx] = dq.peekFirst();

        return result;
    }
}