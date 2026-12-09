class Solution {
    StringBuilder sb = new StringBuilder();

    public List<String> letterCombinations(String digits) {
        HashMap<Integer,String> map = new HashMap<>();

        mappingOfDigits(map);

        List<String> letterCombinations = new ArrayList<>();

        genrateCombinations(0, map,digits,letterCombinations);

        return letterCombinations;
    }

    public void genrateCombinations(int i ,HashMap<Integer,String> map, String digits ,List<String> letterCombinations  ){
        int n = digits.length();
        if(i == n) {
            letterCombinations.add(sb.toString());
            return;
        }

        String letters = map.get(digits.charAt(i)-'0');

        for(char c : letters.toCharArray()){
            sb.append(c);
            genrateCombinations(i+1,map,digits,letterCombinations );
            sb.deleteCharAt(sb.length()-1);
        }
    }

    public void mappingOfDigits(HashMap<Integer,String> map){
        map.put(2,"abc");
        map.put(3,"def");
        map.put(4,"ghi");
        map.put(5,"jkl");
        map.put(6,"mno");
        map.put(7,"pqrs");
        map.put(8,"tuv");
        map.put(9,"wxyz");
    }
}