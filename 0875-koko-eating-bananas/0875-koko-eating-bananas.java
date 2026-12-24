class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start = 1;
        int end = 0;
        for(int num:piles){
            end = Math.max(end, num);
        }
        int ans = -1;

        while(start <= end){
            int mid = start + (end - start)/2;

            if(canKokoEat(piles, mid, h)){
                ans = mid;
                end = mid-1;
            }else{
                start = mid+1;
            }
        }
        return ans;
    }

    public boolean canKokoEat(int[] piles, int k, int h){
        int currHour = 0;

        for(int banana:piles){

            currHour +=(banana + k - 1) / k;

            if(currHour > h) return false;
            
        }
        return true;
    }
}