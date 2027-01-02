class Solution {
    public int secondHighest(String s) {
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

            }
        }    

        return secHighest;
    }
}