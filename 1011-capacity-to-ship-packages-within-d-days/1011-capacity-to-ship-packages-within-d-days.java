class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int start = Arrays.stream(weights).max().getAsInt();;
        int end = Arrays.stream(weights).sum();
        int ans = 0;

        while(start <= end){
            int mid = start + (end - start)/2;

            if(helper(weights, days, mid)){
                ans = mid;
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }

        return ans;
        
    }
    public boolean helper(int[] weights, int days, int capacity){
        int currDay = 1;
        int currWeight = 0;
        for(int weight:weights){

            if(currWeight + weight > capacity){
                currDay++;
                currWeight = 0;
            }

            currWeight += weight;

        }

        return currDay <= days;

    }
}