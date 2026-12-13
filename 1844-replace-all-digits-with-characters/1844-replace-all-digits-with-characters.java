class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);

        for(int i=1; i<s.length(); i += 2){
            int digit = s.charAt(i)-'0';
            char c = (char)(s.charAt(i-1) + digit);
            sb.setCharAt(i,c);
        } 
        return sb.toString();
    }
}