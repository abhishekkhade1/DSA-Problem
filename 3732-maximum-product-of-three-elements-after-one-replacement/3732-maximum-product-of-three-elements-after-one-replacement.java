class Solution {
    public long maxProduct(int[] nums) {

        long first = 0;  // largest absolute value
        long second = 0; // second largest absolute value

        for (int num : nums) {
            long x = Math.abs(num);

            if (x > first) {
                second = first;
                first = x;
            } else if (x > second) {
                second = x;
            }
        }

        return first * second * 100000L;
    }
}
