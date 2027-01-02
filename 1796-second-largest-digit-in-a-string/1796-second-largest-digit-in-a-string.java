class Solution {
    public int secondHighest(String s) {
        // boolean[] digit = new boolean[10];
        int highest = -1 , secHighest = -1;


        for(char c : s.toCharArray()){
            if(Character.isDigit(c)) {
               int digit =  c-'0';

                if(highest < digit) {
                    secHighest = highest;
                    highest = digit;
                }else if(highest > digit && secHighest < digit)  {
                     secHighest = digit;
                }             
                // digit['] = true;
            }
        }    

        // int cnt = 0;
        // for(int i=9; i>=0; i--){
        //     if(digit[i]){
        //         if(cnt == 0) cnt++;
        //         else return i;
        //     }
        // }
        return secHighest;
    }
}