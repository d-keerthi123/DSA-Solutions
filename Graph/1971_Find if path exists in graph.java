class Solution {
    public static boolean dfs(ArrayList<ArrayList<Integer>> graph,int curr, int destination, boolean[] visited) {

        // Mark current vertex as visited
        visited[curr] = true;
        
        if(curr==destination){
            return true;
        }

        // Visit all unvisited neighbours
        for(int neighbour : graph.get(curr)) {

            if(!visited[neighbour]) {
                if(dfs(graph, neighbour,destination, visited)){
                    return true;
                }
            }
        }

        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        int V=n;
        // Create adjacency list
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for(int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        // Add edges (Undirected graph)
        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited = new boolean[V];

        return dfs(graph,source,destination,visited);
        
    }
}
