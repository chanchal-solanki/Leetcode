class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> permute = new ArrayList<>();
        permutations(0,nums,new LinkedHashSet<>(),permute);
        return permute;        
    }

    public void permutations(int start ,int[] nums,Set<Integer> set ,List<List<Integer>> permute){
        int n = nums.length;

        if(set.size() == n ) {
            permute.add(new ArrayList<>(List.copyOf(set)));
            return;
        }

        for(int i=0; i<n; i++){
            if(set.contains(nums[i])) continue;
            set.add(nums[i]);
            permutations(i,nums,set,permute);
            set.remove(nums[i]);
        }
    }
}