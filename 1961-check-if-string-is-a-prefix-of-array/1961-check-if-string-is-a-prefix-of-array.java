class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0; 
        int j = 0;

        while(i<s.length() &&  j<words.length){
            String word = words[j];
            int n = word.length();

            if(s.length()-i < n)return false;

            if(!word.equals(s.substring(i,i+n))) return false;
            i += n;
            j++;
        }
        return i == s.length();
    }
}