class Solution {
    List<Integer> combinations = new ArrayList<>();

    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> combineAns = new ArrayList<>();
        possibleCombinations(1,n,k, combineAns);
        return combineAns;
    }
    public void possibleCombinations(int i, int n, int k, List<List<Integer>> combineAns){
        if(combinations.size() == k) combineAns.add(new ArrayList<>(combinations));

        for(int j=i; j<=n; j++){
            combinations.add(j);
            possibleCombinations(j+1,n,k, combineAns);
            combinations.remove(combinations.size()-1);
        }
    }
}