
import java.util.*;

public class EIUDFS2 {
    static StringBuilder sb = new StringBuilder();

    static class Vertex {
        int id;
        boolean visited = false;
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();
    }

    static void dfs(Vertex root) {
        root.visited = true;
        sb.append(root.id).append(" "); //print node visit

        root.adjacentVertices.sort(
            (a, b) -> Integer.compare(a.id, b.id) //sort adjacent vertices by id in ascending order
        );

        for (Vertex next : root.adjacentVertices) {
            if (!next.visited) {
                dfs(next);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        Vertex[] graph = new Vertex[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new Vertex();
            graph[i].id = i;
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph[u].adjacentVertices.add(graph[v]);
            graph[v].adjacentVertices.add(graph[u]);
        }

        dfs(graph[0]); //goi tu cai goc la graph[0] (node 0)

        System.out.println(sb);
    }
}
