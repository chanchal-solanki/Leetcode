class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i] , i);
        }

        for(int[] operation : operations){
            int original = operation[0];
            int replace = operation[1];

            int indx = map.get(original);
            nums[indx] = replace;

            map.remove(original);
            map.put(replace,indx);
        }
        return nums;
    }
}