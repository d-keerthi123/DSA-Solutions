//TC:O(V+E)

class Solution {
    public boolean isBipartite(int V, int[][] edges) {
        //build a graph
         @SuppressWarnings("unchecked")
        ArrayList<Integer>[] graph= new ArrayList[V];
        
        for(int i=0;i<V;i++){
            graph[i]= new ArrayList<>();
        }
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            
            graph[u].add(v);
            graph[v].add(u);
            
        }
        // -1 = uncoloured
        int[] colour= new int[V];
        
        for(int i=0;i<V;i++){
            colour[i] =-1; //initially no colour
        }
        
        //BFS
        Queue<Integer> q= new LinkedList<>();
        
        // handle disconnected graph
        for(int i=0;i<graph.length;i++){
            if(colour[i]==-1){
                q.add(i);
                colour[i]=0; 
                
                while(!q.isEmpty()){
                    
                    int curr=q.remove();
                    
                    //get neighbours of curr
                    for(int j=0;j<graph[curr].size();j++){
                        int neighbour=graph[curr].get(j);
                        
                        if(colour[neighbour] == -1){
                            int nextColour = colour[curr]== 0?1 :0; // if neighbour has no colour, then we will give opposite colour of the curr node
                            colour[neighbour] = nextColour;
                            q.add(neighbour);
                            
                        }else if(colour[neighbour] == colour[curr]){
                            return false; // non bipartite
                        }
                    }
                }
            }
        }
        
        return true;
    }
}
==============================================================================================================================================
//DFS


class Solution {
    public boolean dfs( ArrayList<ArrayList<Integer>> adj,int curr, int color[],int currColor){

        color[curr]=currColor;

        for(int i=0;i<adj.get(curr).size();i++){
            int n=adj.get(curr).get(i);

            if(color[n]==color[curr]){
                return false;
            }
            //node not visited
            if(color[n]==-1){
                color[n]=1-color[curr];
                if(dfs(adj,n,color,color[n])==false){
                    return false;
                }
            }

            
        }

        return true;
    }


    public boolean isBipartite(int[][] graph) {
        int V=graph.length;

        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0; i<graph.length; i++){
            for(int j=0; j<graph[i].length; j++){
                adj.get(i).add(graph[i][j]);
            }
        }

        int color[]=new int[V];
        Arrays.fill(color,-1);

        for(int i=0;i<V;i++){
            if(color[i]==-1){
                if(dfs(adj,i,color,0)==false){
                    return false;
                }
            }
        }

        return true;
    }
}
