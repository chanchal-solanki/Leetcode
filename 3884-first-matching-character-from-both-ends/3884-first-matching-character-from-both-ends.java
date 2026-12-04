class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        if(n== 1) return 0;
        // if(n%2 ==0) n--;

        for(int i=0; i<=n/2; i++){
            if(s.charAt(i) == s.charAt(n-i-1)) return i;
        }    
        return -1;
    }
}