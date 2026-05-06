import java.util.*;

// User function Template for Java

class Solution {

    public int[] bellmanFord(int V, int[][] edges, int src) {

        // to store answer
        int[] shortestDist = new int[V];

        Arrays.fill(shortestDist, (int) 1e8);

        shortestDist[src] = 0;

        // Relax all edges V-1 times
        for (int i = 1; i <= V; i++) {

            for (int[] edge : edges) {

                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                if (shortestDist[u] != (int) 1e8 &&
                        shortestDist[u] + wt < shortestDist[v]) {

                    // Negative cycle check
                    if (i == V) {
                        return new int[]{-1};
                    }

                    shortestDist[v] = shortestDist[u] + wt;
                }
            }
        }

        return shortestDist;
    }

    // Main Method
    public static void main(String[] args) {

        Solution obj = new Solution();

        int V = 5;

        // edges = {u, v, weight}
        int[][] edges = {
                {0, 1, -1},
                {0, 2, 4},
                {1, 2, 3},
                {1, 3, 2},
                {1, 4, 2},
                {3, 2, 5},
                {3, 1, 1},
                {4, 3, -3}
        };

        int src = 0;

        int[] ans = obj.bellmanFord(V, edges, src);

        // Print Result
        if (ans.length == 1 && ans[0] == -1) {
            System.out.println("Negative Weight Cycle Found");
        } else {
            System.out.println("Shortest distances from source " + src + ":");

            for (int i = 0; i < ans.length; i++) {
                System.out.println("Node " + i + " -> " + ans[i]);
            }
        }
    }
}