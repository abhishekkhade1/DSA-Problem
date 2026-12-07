class Solution {
    public int minimumBuckets(String hamsters) {
        int foodBucket = 0;

        char[] arr = hamsters.toCharArray();
        int n = arr.length;

        for(int i=0; i < n; i++){

            if(arr[i] == 'H'){

                if( (i > 0 && arr[i-1]=='B') || (i+1 < n && arr[i+1] == 'B') ){
                    continue;
                }

                if( i + 1 < n  && arr[i+1] == '.'){
                    arr[i+1] = 'B';
                    foodBucket++;

                }
                else if( i > 0 && arr[i-1] == '.'){
                    arr[i-1] = 'B';
                    foodBucket++;
                }
                else{
                    return -1;
                }

            }

        }

        return foodBucket;
        
    }
}