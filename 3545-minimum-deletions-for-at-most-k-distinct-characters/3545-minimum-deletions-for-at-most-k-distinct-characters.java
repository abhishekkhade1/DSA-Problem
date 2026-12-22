class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for(int i = 0; i< s.length(); i++){
            freq[s.charAt(i)-'a']++;
        }

        int count = 0;
        for(int i=0; i<26;i++){
            if(freq[i] > 0){
                count++;
            }
        }
        Arrays.sort(freq);

        int d = count - k;
        if(d <= 0) return 0;
        int sum = 0;

        for(int i = 0; i<26; i++){
            if(d > 0 && freq[i] > 0){
                sum+=freq[i];
                d--;
            }
        }

        return sum;






    }
}