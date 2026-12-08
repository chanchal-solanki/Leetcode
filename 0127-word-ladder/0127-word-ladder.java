class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        boolean[] visited = new boolean[wordList.size()];

        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        int count = 0;

        while(!q.isEmpty()){
            int size = q.size();

            while(size-->0){
                String curr = q.poll();

                if(curr.equals(endWord) ) return count+1;

                for( int idx =0 ; idx<wordList.size(); idx++){
                    String word = wordList.get(idx);
                    int diff = 0;
                    for(int i=0; i<word.length(); i++){
                        if(curr.charAt(i) != word.charAt(i)) diff++;
                        // System.out.print("check");
                    }
                    if(diff == 1 && !visited[idx]) {
                        // System.out.print("put");
                        q.offer(word);
                        visited[idx] = true;
                    }
                }

            }
            count++;
        }    
        return 0;
    }
}