import java.util.*;

public class LinkStateDijkstra {
    static final int INF = 999_999; // match prompt: use 999999 for INF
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
        System.out.print("Enter source node index (0.." + (n-1) + "): ");
        int src = sc.nextInt();
        while (src < 0 || src >= n) {
            System.out.print("Invalid source index. Enter source node index (0.." + (n-1) + "): ");
            src = sc.nextInt();
        }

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

        System.out.print("Enter dest to show path (0.." + (n-1) + "): ");
        int dest = sc.nextInt();
        while (dest < 0 || dest >= n) {
            System.out.print("Invalid dest index. Enter dest (0.." + (n-1) + "): ");
            dest = sc.nextInt();
        }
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

/*
Number of nodes: 2
Enter adjacency weight matrix (use 999999 for INF):
4
5
2
8
Enter source node index (0..1): 1
Shortest distances from 1:
To 0 cost=2
To 1 cost=0
Enter dest to show path (0..1): 0
Path: [1, 0] cost=2
*/
