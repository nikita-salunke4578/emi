import java.util.Arrays;

public class TSPBranchAndBound {

    static int N = 4; // Number of cities
    static int finalRes = Integer.MAX_VALUE;
    static int[] finalPath = new int[N + 1];

    static void copyToFinal(int[] currPath) {
        for (int i = 0; i < N; i++)
            finalPath[i] = currPath[i];
        finalPath[N] = currPath[0];
    }

    static int firstMin(int[][] adj, int i) {
        int min = Integer.MAX_VALUE;
        for (int k = 0; k < N; k++)
            if (adj[i][k] < min && i != k)
                min = adj[i][k];
        return min;
    }

    static int secondMin(int[][] adj, int i) {
        int first = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int j = 0; j < N; j++) {
            if (i == j) continue;

            if (adj[i][j] <= first) {
                second = first;
                first = adj[i][j];
            } else if (adj[i][j] < second) {
                second = adj[i][j];
            }
        }
        return second;
    }

    static void tspRec(int[][] adj, int currBound, int currWeight,
                       int level, int[] currPath, boolean[] visited) {

        if (level == N) {
            if (adj[currPath[level - 1]][currPath[0]] != 0) {
                int currRes = currWeight +
                        adj[currPath[level - 1]][currPath[0]];

                if (currRes < finalRes) {
                    copyToFinal(currPath);
                    finalRes = currRes;
                }
            }
            return;
        }

        for (int i = 0; i < N; i++) {
            if (adj[currPath[level - 1]][i] != 0 && !visited[i]) {
                int temp = currBound;
                currWeight += adj[currPath[level - 1]][i];

                if (level == 1)
                    currBound -= ((firstMin(adj, currPath[level - 1]) +
                            firstMin(adj, i)) / 2);
                else
                    currBound -= ((secondMin(adj, currPath[level - 1]) +
                            firstMin(adj, i)) / 2);

                if (currBound + currWeight < finalRes) {
                    currPath[level] = i;
                    visited[i] = true;

                    tspRec(adj, currBound, currWeight,
                            level + 1, currPath, visited);
                }

                currWeight -= adj[currPath[level - 1]][i];
                currBound = temp;

                Arrays.fill(visited, false);
                for (int j = 0; j <= level - 1; j++)
                    visited[currPath[j]] = true;
            }
        }
    }

    static void tsp(int[][] adj) {
        int[] currPath = new int[N + 1];
        boolean[] visited = new boolean[N];

        int currBound = 0;
        Arrays.fill(currPath, -1);

        for (int i = 0; i < N; i++)
            currBound += (firstMin(adj, i) + secondMin(adj, i));

        currBound = (currBound % 2 == 1) ? currBound / 2 + 1 : currBound / 2;

        visited[0] = true;
        currPath[0] = 0;

        tspRec(adj, currBound, 0, 1, currPath, visited);

        System.out.println("Minimum cost: " + finalRes);
        System.out.print("Path: ");
        for (int i = 0; i <= N; i++)
            System.out.print(finalPath[i] + " ");
    }

    public static void main(String[] args) {
        int[][] adj = {
                {0, 10, 15, 20},
                {10, 0, 35, 25},
                {15, 35, 0, 30},
                {20, 25, 30, 0}
        };

        tsp(adj);
    }
}