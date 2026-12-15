//TC:O(V+E)

class Solution {
    public boolean isCyclic(int V, int[][] edges) {
        //build graph
        @SuppressWarnings("unchecked")
        ArrayList<Integer>[] graph= new ArrayList[V];
        for(int i=0;i<V;i++){
            graph[i]=new ArrayList<>();
        }
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            
            graph[u].add(v);
            
        }
        boolean[] visited= new boolean[V];
        
        boolean[] stack= new boolean[V];
        
        for(int i=0;i<V;i++){
            if(!visited[i]){
                if(isCyclicUtil(graph,i,visited,stack)){
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean isCyclicUtil( ArrayList<Integer>[] graph,int curr,boolean[] visited,
    boolean[] stack){
        
        visited[curr]=true;
        stack[curr]=true;
        
        //get neighbours for curr
        for(int i=0;i<graph[curr].size();i++){
            int neighbour= graph[curr].get(i);
            if(stack[neighbour]==true){
                return true; //cycle exits
            }
            
            if(!visited[neighbour]){
                if(isCyclicUtil(graph,neighbour,visited,stack)){
                    return true;
                }
            }
            
        }
        stack[curr]=false; //After all neighbors are processed, remove the current node from the recursion stack (stack[curr] = false
        return false;
    }
}

==========================================================================================================================================================
class Solution {
    public boolean dfs(ArrayList<ArrayList<Integer>> adj ,boolean[] visited, boolean isRecursion[],int curr){
        
        visited[curr]=true;
        isRecursion[curr]=true;
        
        for(int i=0;i<adj.get(curr).size();i++){
            int n=adj.get(curr).get(i);
            
            if(!visited[n]){
                if(dfs(adj,visited,isRecursion,n)){
                    return true;
                }
            }else if(isRecursion[n]){
                return true;
            }
        }
        
        isRecursion[curr]=false;
        return false;
    }
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int v=adj.size();
        boolean[] visited=new boolean[v];
        boolean[] isRecursion=new boolean[v];
        
        for(int i=0;i<v;i++){
            if(!visited[i]){
                if(dfs(adj,visited,isRecursion,i)){
                    return true;
                }
            }
        }
        
        return false;
    }
}
