
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Scanner;

public class eibridge {

    static class Edge {
        int id;
        Vertex vertex;

        public Edge(int id, Vertex vertex) {
            this.id = id;
            this.vertex = vertex;
        }
    }

    static class Vertex {
        int id;
        boolean visited;
        ArrayList<Edge> adjacentVertices = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }
    }

    static StringBuilder sb = new StringBuilder();

    static boolean bfs(Vertex root, Vertex target, int skipId, Vertex[] graph) {

        for (Vertex vertex : graph) {
            vertex.visited = false;
        }

        root.visited = true;

        ArrayDeque<Vertex> queue = new ArrayDeque<>();
        queue.offer(root);

        while (!queue.isEmpty()) {

            Vertex u = queue.poll();

            if (u == target) {
                return true;
            }

            for (Edge edge : u.adjacentVertices) {

                if (edge.id == skipId) {
                    continue;
                }

                Vertex vertex = edge.vertex;

                if (!vertex.visited) {
                    vertex.visited = true;
                    queue.offer(vertex);
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int q = sc.nextInt();

        Vertex[] graph = new Vertex[n];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }

        // Input edges
        for (int i = 0; i < m; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            graph[u].adjacentVertices.add(new Edge(i, graph[v]));
            graph[v].adjacentVertices.add(new Edge(i, graph[u]));
        }

        // Sort adjacent vertices
        for (Vertex vertex : graph) {
            vertex.adjacentVertices.sort(
                (s1, s2) -> Integer.compare(
                    s1.vertex.id, s2.vertex.id
                )
            );
        }

        // Process queries
        for (int i = 0; i < q; i++) {

            int a = sc.nextInt();
            int b = sc.nextInt();

            int skipId = -1;

            for (Edge edge : graph[a].adjacentVertices) {
                if (edge.vertex.id == b) {
                    skipId = edge.id;
                    break;
                }
            }

            if (skipId == -1) {
                sb.append("N\n");
                continue;
            }

            if (bfs(graph[a], graph[b], skipId, graph)) {
                sb.append("N\n");
            } else {
                sb.append("Y\n");
            }
        }

        System.out.print(sb);
    }
}
