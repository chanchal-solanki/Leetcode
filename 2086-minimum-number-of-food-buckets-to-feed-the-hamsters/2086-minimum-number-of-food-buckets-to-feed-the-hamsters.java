class Solution {
    public int minimumBuckets(String s) {
        int n = s.length();
        boolean[] food = new boolean[n];
         int count = 0;
        for(int i=0; i<n; i++){
            if(s.charAt(i) == '.') continue;

            // if(i-2 >= 0 && s.charAt(i-2) == 'H') continue;

            // if(i+1 < n && s.charAt(i+1) == '.') count++;
            // else if(i-1 >= 0 && s.charAt(i-1) == '.') count++;
            // else return -1;

            // if(c == '.') continue;
            if(i-1 >= 0 && food[i-1]) continue;
            if(i+1 < n && s.charAt(i+1) == '.') food[i+1] = true;
            else if(i-1 >= 0 && s.charAt(i-1) == '.') food[i-1] = true;
            else return -1;
        }   
       
        for(boolean f : food) if(f) count++;
        return count;
    }
}