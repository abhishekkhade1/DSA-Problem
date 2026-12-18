class Solution {
    public int minSwaps(int[] nums) {
        int k = Arrays.stream(nums).sum(); //size for window
        int n = nums.length;

        if(k == 0 || k == n) return 0;

        int i = 0;
        int j = 0;
        int maxCount = 0;
        int currOnes = 0;

        while(j < n*2){

            if(nums[j % n] == 1){
                currOnes++;
            }

            if(j - i + 1 > k){
                currOnes -= nums[i%n];
                i++;
            }
            maxCount = Math.max(currOnes, maxCount);
            j++;
        }
        return k - maxCount;

    }
}