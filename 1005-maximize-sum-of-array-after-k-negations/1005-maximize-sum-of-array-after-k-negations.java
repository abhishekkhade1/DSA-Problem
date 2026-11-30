class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        
        //  Flip negative numbers to positive as long as k > 0

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0 && k > 0) {
                nums[i] = -nums[i];
                k--;
            }
        }
        
        // Calculate the current sum and find the minimum element

        int sum = 0;
        int minElement = Integer.MAX_VALUE;
        
        for (int num : nums) {
            sum += num;
            if (num < minElement) {
                minElement = num;
            }
        }
        
        // If k is still odd, negate the smallest element twice-weight loss
        
        if (k % 2 != 0) {
            sum -= 2 * minElement;
        }
        
        return sum;
    }
}
