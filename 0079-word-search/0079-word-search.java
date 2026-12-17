class Solution {
    public boolean exist(char[][] board, String s) {
        int m = board.length;
        int n = board[0].length;

        boolean [][] visited = new boolean[m][n];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(s.charAt(0) ==  board[i][j]){
                   if(dfs(i,j,0,visited,board,s)) return true;
                }
            }
        }
        return false;
    }

    public boolean dfs(int i, int j, int idx , boolean[][] visited,char[][] board, String s){
        if(idx == s.length()) return true;

        if(i<0 || j<0 || i>=board.length || j>= board[0].length || visited[i][j] || s.charAt(idx) != board[i][j] ) return false;

        visited[i][j] = true;

        if(dfs(i,j+1,idx+1, visited,board,s) || dfs(i,j-1,idx+1, visited,board,s) ||dfs(i-1,j,idx+1, visited,board,s) ||dfs(i+1,j,idx+1, visited,board,s) ) return true;

        visited[i][j] = false;
        return false;
    }
}