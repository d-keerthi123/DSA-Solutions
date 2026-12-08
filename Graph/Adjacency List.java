import java.util.*;

public class Graph {

    public static void main(String[] args) {

        int V = 4;

        int[][] edges = {
            {0, 1},
            {0, 2},
            {0, 3},
            {1, 3},
            {2, 3}
        };

        // Create adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        // Initialize empty lists for every vertex
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Add edges
        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);  // Undirected graph
        }

        // Print adjacency list
        for (int i = 0; i < V; i++) {
            System.out.println(i + " -> " + adj.get(i));
        }
    }
}
