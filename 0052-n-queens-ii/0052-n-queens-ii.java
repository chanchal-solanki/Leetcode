class Solution {
    public int totalNQueens(int n) {
        return numOfSol(0,n,new boolean[n][n]);
    }

    public int numOfSol(int i, int n, boolean [][] visited){
        if(i == n) return 1;

        int ans = 0;
        for(int j=0; j<n; j++){
            if(isSafe(i,j,visited,n)){
                visited[i][j] = true;
                ans += numOfSol(i+1,n,visited);
                visited[i][j] = false;
            }
        }
        return ans;
    }
    public boolean isSafe(int i, int j, boolean[][] visited , int n){
        for(int row = 0; row<n; row++) 
            if(visited[row][j]) return false;

        int row = i;
        int col = j;

        while(row >=0 && col >= 0)
            if(visited[row--][col--]) return false;

        row = i ; col = j;
        while(row >=0 && col < n)
            if(visited[row--][col++]) return false;
        
        return true;
    }
}