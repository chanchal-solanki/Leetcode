class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last,-1);
        long ans = 0;

        for(int i=0; i<n; i++){
            char c = s.charAt(i);
            int idx = c-'a';
            ans += (long)(i-last[idx] )*(n-i);
            last[idx] = i;
        }    
        return ans;
    }
}