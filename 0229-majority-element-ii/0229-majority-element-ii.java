class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        int threshold = nums.length / 3;

        for (int num : nums) {
            int count = freq.getOrDefault(num, 0) + 1;
            freq.put(num, count);

            // Add exactly once when count crosses n/3
            if (count == threshold + 1) {
                ans.add(num);
            }
        }

        return ans;
    }
}
