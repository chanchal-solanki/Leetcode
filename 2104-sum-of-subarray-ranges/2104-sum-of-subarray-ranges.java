class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;

        for(int i=0; i<nums.length; i++){
            int largest = Integer.MIN_VALUE;
            int smallest = Integer.MAX_VALUE;

            for(int j = i; j<nums.length; j++){
                largest = Math.max(nums[j],largest);
                smallest = Math.min(nums[j],smallest);

                ans += largest-smallest;
            }
        }
        return ans;
    }
}