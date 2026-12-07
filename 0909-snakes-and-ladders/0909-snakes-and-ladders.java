class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        boolean[][] visited = new boolean[n][n];

        Queue<Integer> q = new LinkedList<>();
        q.offer(1);
        visited[n-1][0] = true;

        int moves = 0;

        while(!q.isEmpty()){
            int size = q.size();
 
            while(size-->0){
                int curr = q.poll();
                
                for(int dice = curr +1 ; dice <= Math.min(curr+6, n*n); dice++){
                    int row = n-1-((dice-1)/n);
                    int col = (dice-1)%n;

                    if((row % 2 == 0 && n%2 == 0) || (row % 2 != 0 && n%2 != 0)) col = n-1-col;
                
                    int next = (board[row][col] != -1) ? board[row][col] : dice;

                    if(next == n*n) return moves+1;

                    if(!visited[row][col]){
                        visited[row][col] = true;
                        q.offer(next);
                    }
                }
            }
            moves++;
        }
        return -1;
    }
}

// System.out.println(row);
// System.out.println(col);
// System.out.println(dice);