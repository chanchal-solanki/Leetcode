class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adjList = new ArrayList<>();

        for(int i=0; i<numCourses; i++) adjList.add(new ArrayList<>());

        for(int [] pre : prerequisites){
            adjList.get(pre[1]).add(pre[0]);
        }

        int[] indegree = new int[numCourses];
        for(List<Integer> adj : adjList){
            for(int a : adj) indegree[a]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i<indegree.length; i++) {
            if(indegree[i] == 0) q.offer(i);
        }

        int[] order = new int[numCourses]; 
        int idx = 0;

        while(!q.isEmpty()){
            int top = q.poll();
            order[idx++] = top;

            for(int adj :  adjList.get(top)){
                indegree[adj]--;

                if(indegree[adj] == 0) q.offer(adj);
            }
        }
       
        return (numCourses == idx) ? order : new int[0];
    }
}