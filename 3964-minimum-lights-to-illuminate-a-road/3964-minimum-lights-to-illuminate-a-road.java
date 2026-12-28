class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        for(int i = 0; i < n; i++) {
            if(lights[i] == 0) continue;
            int v = lights[i];
            lights[i] = 0;
            int towardsLeft = Math.min(i,v);
            int leftIdx = i-towardsLeft;
            lights[leftIdx] = Math.max(lights[leftIdx], v+towardsLeft+1);
        }

        int r = 0;
        int runningSum = 0;
        for(int i = 0; i < n; i++) {
            runningSum = Math.max(runningSum, lights[i]);
            if(runningSum == 0) {
                r++;
                runningSum = 2;
                continue;
            }
            runningSum--;
        }
        return r;
    }
}