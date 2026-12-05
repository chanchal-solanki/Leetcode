class Solution {
    public String resultingString(String s) {
        if(s.length() == 1) return s;

        Stack<Character> st = new Stack<>();
        

        for(char c : s.toCharArray()){
            if(!st.isEmpty()){
                int diff = Math.abs((st.peek()-0)-(c-0));
                if(diff == 1|| diff == 25) {
                    st.pop();
                    continue;
                }
            }
            st.push(c);
        } 

        StringBuilder ans = new StringBuilder();

        while(!st.isEmpty()) ans.append(st.pop());
        ans.reverse();
        return ans.toString();    
    }
}