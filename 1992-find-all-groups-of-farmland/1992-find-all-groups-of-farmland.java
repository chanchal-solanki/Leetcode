class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        boolean[][] visited = new boolean[m][n];
        List<int []> ans = new ArrayList<>();

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(land[i][j] == 1 && !visited[i][j]){
                    int[] group = new int[4];
                    group[0] = i;
                    group[1] = j;
                    group[2] = i;
                    group[3] = j;
                    dfs(i,j,land,group,visited);

                    ans.add(group);
                }
            }
        }

        int[][] farmLand = new int[ans.size()][4];
        for(int i =0; i<ans.size(); i++){
            for(int j=0; j<4; j++){
                farmLand[i][j] = ans.get(i)[j];
            }
        }

        return farmLand;
        
    }
    public void dfs(int i, int j, int[][] land, int[] group ,  boolean[][] visited){
        int m = land.length;
        int n = land[0].length;

        if(i<0 || i>=m || j<0 || j >=n || land[i][j] != 1|| visited[i][j]) return;

        visited[i][j] = true;

        group[2] = Math.max(group[2],i);
        group[3] = Math.max(group[3] ,j);

        dfs(i+1,j,land,group,visited);
        dfs(i,j+1,land,group,visited);
        dfs(i,j-1,land,group,visited);
        dfs(i-1,j,land,group,visited);
    }
}