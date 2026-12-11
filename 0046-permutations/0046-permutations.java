class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(0,nums,ans);
        return ans;
    }
    
    public static void backtrack(int idx,int[] arr,List<List<Integer>> ans){
        if(idx == arr.length){
            ArrayList<Integer> list = new ArrayList<>();
            for(int i = 0; i<arr.length; i++){
                list.add(arr[i]);
            }
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int i = idx; i<arr.length; i++){
            swap(idx,i,arr);
            backtrack(idx+1,arr,ans);
            swap(idx,i,arr);
        }
    }

    public static void swap(int i, int j,int arr[]){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}