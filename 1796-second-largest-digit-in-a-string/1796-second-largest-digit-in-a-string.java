class Solution {
    public int secondHighest(String s) {
        boolean[] digit = new boolean[10];

        for(char c : s.toCharArray()){
            if(Character.isDigit(c)) digit[c-'0'] = true;
        }    

        int cnt = 0;
        for(int i=9; i>=0; i--){
            if(digit[i]){
                if(cnt == 0) cnt++;
                else return i;
            }

        }
        return -1;
    }
}