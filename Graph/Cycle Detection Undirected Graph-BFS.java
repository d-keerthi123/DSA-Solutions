class Solution {
    class Pair{
        int v;
        int parent;
        
        Pair(int v,int parent){
            this.v=v;
            this.parent=parent;
        }
    }
    public  boolean bfs(ArrayList<ArrayList<Integer>> adj,boolean[] visited,int start){
        
        Queue<Pair> q= new LinkedList<>();
        
        visited[ start]=true;
        q.add(new Pair( start,-1));
        
        while(!q.isEmpty()){
            Pair curr=q.remove();
            
            for(int i=0;i<adj.get(curr.v).size();i++){
                int n=adj.get(curr.v).get(i);
                
                if(!visited[n]){
                    visited[n]=true;
                    q.add(new Pair(n,curr.v));
                }else if( n != curr.parent){
                    return true;
                }
            }
        }
        
        return false;
    }
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int V=adj.size();
        
        boolean[] visited=new boolean[V];
       
        
         for(int i=0;i<V;i++){
             if(!visited[i]){
                 if(bfs(adj,visited,i)){
                     return true;
                 }
             }
         }
        return false;
    }
}
