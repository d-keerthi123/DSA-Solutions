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

        // Create adjacency matrix
        int[][] adj = new int[V][V];

        // Add edges
        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int v = edges[i][1];

            adj[u][v] = 1;
            adj[v][u] = 1;  // Undirected graph
        }

        // Print adjacency matrix
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                System.out.print(adj[i][j] + " ");
            }
            System.out.println();
        }
    }
}
