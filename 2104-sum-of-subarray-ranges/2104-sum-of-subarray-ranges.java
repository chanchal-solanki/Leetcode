class Solution {
    public long subArrayRanges(int[] nums) {
        return maxsubararySum(nums) - minsubararySum(nums);
    }

    public long minsubararySum(int[] arr){
        int n = arr.length;
        int[] nse = new int[n];
        int[] pse = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = n-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) st.pop();

            nse[i] = st.isEmpty() ? n : st.peek(); 
            st.push(i);
        }

        st.clear();

        for(int i =0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]) st.pop();

            pse[i] = st.isEmpty() ? -1 : st.peek(); 
            st.push(i);
        }

        long count = 0;

        for(int i=0; i<n; i++){
            long left = i - pse[i];
            long right = nse[i] - i ;

            count += left*right*arr[i];
        }
        return count;
    }

    public long maxsubararySum(int[] arr){
        int n = arr.length;
        int[] nge = new int[n];
        int[] pge = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = n-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()] <= arr[i]) st.pop();

            nge[i] = st.isEmpty() ? n : st.peek(); 
            st.push(i);
        }

        st.clear();

        for(int i =0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()] < arr[i]) st.pop();

            pge[i] = st.isEmpty() ? -1 : st.peek(); 
            st.push(i);
        }

        long count = 0; 

        for(int i=0; i<n; i++){
            long left = i - pge[i];
            long right = nge[i] - i ;

            count += left*right*arr[i];
        }
        return count;
    }


}