//TC:O(V+E) V or E , the greater one controls the bfs Tc
//SC:O(V)
// You're adding every neighbor to the queue, even if it has already been visited.
// You check visited[curr] only after removing an element from the queue.
// This still works for correctness in a finite graph, but it can insert duplicate vertices many times, making the algorithm inefficient.
//Mark a vertex as visited when you add it to the queue, not when you remove it.

class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        boolean visited[]= new boolean[adj.size()];
        ArrayList<Integer> ans= new ArrayList<>();
        Queue<Integer> q= new LinkedList<>();
        
        q.add(0);//src 0
        
        while(!q.isEmpty()){
            
            int curr=q.remove();
            
            if(!visited[curr]){
                
                visited[curr]=true;
                
                ans.add(curr);
                
                //get neighbours of curr node 
                for(int i=0;i<adj.get(curr).size();i++){
                   int neighbour =adj.get(curr).get(i); 
                    q.add(neighbour);
                }
            }
        }
        return ans;
    }
}

=====================================================================================================================================
class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {

        boolean[] visited = new boolean[adj.size()];

        ArrayList<Integer> ans = new ArrayList<>();

        Queue<Integer> q = new LinkedList<>();
        
        visited[0] = true;
        q.add(0);
       

        while(!q.isEmpty()) {

            int curr = q.remove();

            ans.add(curr);

            // Get neighbors of current node
            for(int i = 0; i < adj.get(curr).size(); i++) {

                int neighbour = adj.get(curr).get(i);

                if(!visited[neighbour]) {

                    visited[neighbour] = true;
                    q.add(neighbour);

                }
            }
        }

        return ans;
    }
}

