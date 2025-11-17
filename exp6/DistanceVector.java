import java.util.*;
public class DistanceVector {
    static final int INF = 1_000_000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of nodes: ");
        int n = sc.nextInt();
        int[][] cost = new int[n][n];
        System.out.println("Enter adjacency cost matrix (use 999999 for INF):");
        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                cost[i][j] = sc.nextInt();
            }
        }

        // initialize distance and next hop
        int[][] dist = new int[n][n];
        int[][] next = new int[n][n];
        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                dist[i][j] = cost[i][j];
                next[i][j] = (cost[i][j] < INF && i!=j) ? j : -1;
            }
            dist[i][i] = 0;
            next[i][i] = i;
        }

        boolean changed = true;
        int iter = 0;
        while (changed) {
            changed = false;
            iter++;
            for (int i=0;i<n;i++){
                for (int j=0;j<n;j++){
                    for (int k=0;k<n;k++){
                        if (dist[i][k] < INF && dist[k][j] < INF && dist[i][j] > dist[i][k] + dist[k][j]) {
                            dist[i][j] = dist[i][k] + dist[k][j];
                            next[i][j] = next[i][k];
                            changed = true;
                        }
                    }
                }
            }
            if (iter>n+5) break; // safety
        }

        System.out.println("Distance tables (cost) after convergence:");
        for (int i=0;i<n;i++){
            System.out.println("From node " + i + ":");
            for (int j=0;j<n;j++){
                System.out.println("  to " + j + " cost=" + (dist[i][j]>=INF?"INF":dist[i][j]) + " next=" + next[i][j]);
            }
        }

        // Query path
        System.out.print("Enter source node index: ");
        int sIdx = sc.nextInt();
        System.out.print("Enter dest node index: ");
        int dIdx = sc.nextInt();
        if (dist[sIdx][dIdx] >= INF) {
            System.out.println("No path.");
        } else {
            List<Integer> path = new ArrayList<>();
            int cur = sIdx;
            while (cur != dIdx) {
                path.add(cur);
                cur = next[cur][dIdx];
                if (cur == -1) { System.out.println("Broken path"); break; }
            }
            path.add(dIdx);
            System.out.println("Path: " + path + ", cost=" + dist[sIdx][dIdx]);
        }
        sc.close();
    }
}
