class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long total = 0;
        for(int num : nums) total += num;

        long left = 0;
        long min = Long.MAX_VALUE;
        int idx = 0;

        for(int i =0 ; i<n; i++){
            left += nums[i];
            int len = i+1;

            long first = left / len;
            long last = 0;
            if(len<n) last =  (total-left)/(n-len);
            long avg = Math.abs(first-last);

            if(avg < min) {
                min = avg;
                idx = i;
            }
        }
        return idx;

    }
}