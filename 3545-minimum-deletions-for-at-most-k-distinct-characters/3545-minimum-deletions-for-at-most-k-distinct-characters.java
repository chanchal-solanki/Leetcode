class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        for(char c : s.toCharArray()){
            int idx = c-'a';
            if(freq[idx] == 0) distinct++;
            freq[idx]++;
        }
        int minDeletion = 0;
        while(distinct > k){
            int min = Integer.MAX_VALUE;
            int idx = -1;

            for(int i=0; i<26; i++){
                if(freq[i] < min && freq[i] != 0){
                    min = freq[i];
                    idx = i;
                }
            }
            freq[idx] = 0;
            minDeletion += min;
            distinct--;

        }   
        return minDeletion;
    }
}