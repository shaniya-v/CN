import java.util.*;

public class LinkStateDijkstra {
    static final int INF = 1_000_000;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of nodes: ");
        int n = sc.nextInt();
        int[][] w = new int[n][n];
        System.out.println("Enter adjacency weight matrix (use 999999 for INF):");
        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                w[i][j] = sc.nextInt();
            }
        }
        System.out.print("Enter source node index: ");
        int src = sc.nextInt();

        int[] dist = new int[n];
        int[] prev = new int[n];
        boolean[] vis = new boolean[n];
        Arrays.fill(dist, INF);
        Arrays.fill(prev, -1);
        dist[src] = 0;

        for (int it=0; it<n; it++){
            int u = -1;
            int best = INF;
            for (int i=0;i<n;i++){
                if (!vis[i] && dist[i] < best) { best = dist[i]; u = i; }
            }
            if (u == -1) break;
            vis[u] = true;
            for (int v=0; v<n; v++){
                if (!vis[v] && w[u][v] < INF) {
                    int nd = dist[u] + w[u][v];
                    if (nd < dist[v]) { dist[v] = nd; prev[v] = u; }
                }
            }
        }

        System.out.println("Shortest distances from " + src + ":");
        for (int i=0;i<n;i++) {
            System.out.println("To " + i + " cost=" + (dist[i]>=INF?"INF":dist[i]));
        }

        System.out.print("Enter dest to show path: ");
        int dest = sc.nextInt();
        if (dist[dest] >= INF) {
            System.out.println("No path to " + dest);
        } else {
            List<Integer> path = new ArrayList<>();
            for (int cur = dest; cur != -1; cur = prev[cur]) path.add(cur);
            Collections.reverse(path);
            System.out.println("Path: " + path + " cost=" + dist[dest]);
        }
        sc.close();
    }
}
