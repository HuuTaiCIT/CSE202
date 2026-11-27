
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Scanner;

public class eibridge2 {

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
        ArrayList<Edge> adjacentVertices = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }
    }

    static StringBuilder sb = new StringBuilder();

    static int[] disc;
    static int[] low;
    static int[] parent;
    static int[] parentEdge;
    static int[] nextIndex;

    static int time = 0;

    static boolean[] isBridge;

    // DFS Tarjan iterative
    static void dfs(Vertex[] graph) {

        disc = new int[graph.length];
        low = new int[graph.length];
        parent = new int[graph.length];
        parentEdge = new int[graph.length];
        nextIndex = new int[graph.length];

        isBridge = new boolean[graph.length == 0 ? 0 : getEdgeCount(graph)];

        for (int i = 0; i < graph.length; i++) {
            parent[i] = -1;
            parentEdge[i] = -1;
        }

        ArrayDeque<Vertex> stack = new ArrayDeque<>();

        for (Vertex root : graph) {

            if (disc[root.id] != 0) {
                continue;
            }

            disc[root.id] = low[root.id] = ++time;
            stack.push(root);

            while (!stack.isEmpty()) {

                Vertex u = stack.peek();

                // Vẫn còn cạnh chưa duyệt
                if (nextIndex[u.id] < u.adjacentVertices.size()) {

                    Edge edge = u.adjacentVertices.get(nextIndex[u.id]++);

                    // Bỏ qua cạnh cha
                    if (edge.id == parentEdge[u.id]) {
                        continue;
                    }

                    Vertex v = edge.vertex;

                    if (disc[v.id] == 0) {

                        // Chưa thăm đỉnh v
                        parent[v.id] = u.id;
                        parentEdge[v.id] = edge.id;

                        disc[v.id] = low[v.id] = ++time;

                        stack.push(v);

                    } else {

                        // Cập nhật low bằng cạnh ngược
                        low[u.id] = Math.min(low[u.id], disc[v.id]);
                    }

                } else {

                    // Đã duyệt hết các cạnh của u
                    stack.pop();

                    if (parent[u.id] != -1) {

                        int p = parent[u.id];

                        low[p] = Math.min(low[p], low[u.id]);

                        // Kiểm tra Bridge
                        if (low[u.id] > disc[p]) {
                            isBridge[parentEdge[u.id]] = true;
                        }
                    }
                }
            }
        }
    }

    static int getEdgeCount(Vertex[] graph) {
        int count = 0;

        for (Vertex vertex : graph) {
            count += vertex.adjacentVertices.size();
        }

        return count / 2;
    }

    // Tim ID cua canh a-b bang binary search
    static int findEdgeId(Vertex a, int b) {

        int left = 0;
        int right = a.adjacentVertices.size() - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            int id = a.adjacentVertices.get(mid).vertex.id;

            if (id == b) {
                return a.adjacentVertices.get(mid).id;
            }

            if (id < b) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int q = sc.nextInt();

        Vertex[] graph = new Vertex[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new Vertex(i);
        }

        // Input graph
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

        // Find all bridges
        dfs(graph);

        // Process queries
        for (int i = 0; i < q; i++) {

            int a = sc.nextInt();
            int b = sc.nextInt();

            int edgeId = findEdgeId(graph[a], b);

            if (edgeId != -1 && isBridge[edgeId]) {
                sb.append("Y\n");
            } else {
                sb.append("N\n");
            }
        }

        System.out.print(sb);
    }
}
