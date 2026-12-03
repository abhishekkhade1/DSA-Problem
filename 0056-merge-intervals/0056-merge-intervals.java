class Solution {
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        ArrayList<int []> result  = new ArrayList<>();

        for(int[] interval:intervals){

            if(result.isEmpty() || interval[0] > result.get(result.size()-1)[1]){
                result.add(new int[] {interval[0], interval[1]});
            }
            else{

                int [] last = result.get(result.size()-1);

                last[1] = Math.max(last[1], interval[1]);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}