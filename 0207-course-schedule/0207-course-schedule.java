class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adjList = new ArrayList<>();

        for(int i=0; i<numCourses; i++) adjList.add(new ArrayList<>());

        for(int [] pre : prerequisites){
            adjList.get(pre[0]).add(pre[1]);
        }

        boolean[] visited = new boolean[numCourses];  
        boolean[] pathVisited = new boolean[numCourses];  

        for(int i=0; i<numCourses; i++){
            if(!visited[i])
                if(detectCycle(i,adjList,visited,pathVisited)) return false;
        }

        return true;
    }
    public boolean detectCycle(int i , List<List<Integer>> adjList ,boolean[] visited ,boolean[] pathVisited ){

        visited[i] =true;
        pathVisited[i] = true;

        for(int adj : adjList.get(i)){
            if(visited[adj]) {
                if(pathVisited[adj]) return true;
            }
            else if(detectCycle(adj,adjList,visited,pathVisited)) return true;
        } 
        pathVisited[i] = false;
        return false;
    }
}