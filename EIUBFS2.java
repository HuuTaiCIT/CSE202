import java.util.*;

public class EIUBFS2 {
    static class Vertex {
        int id;
        boolean visited;
        ArrayList<Vertex> neighbors = new ArrayList<>();

        Vertex(int id) {
            this.id = id;
        }
    }

    static void bfs(Vertex start, StringBuilder sb) {
    Queue<Vertex> queue = new ArrayDeque<>();

    start.visited = true;
    queue.offer(start);

    while (!queue.isEmpty()) {
        Vertex u = queue.poll();
        sb.append(u.id).append(' ');

        for (Vertex v : u.neighbors) {
            if (!v.visited) {
                v.visited = true;
                queue.offer(v);
            }
        }
    }
}

    public static void main(String[] args)  {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        Vertex[] graph = new Vertex[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new Vertex(i);
        }

        // Đồ thị có hướng: chỉ thêm cạnh u -> v
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph[u].neighbors.add(graph[v]);
            graph[v].neighbors.add(graph[u]);
        }

        // Xét các đỉnh kề theo thứ tự tăng dần
        for (Vertex v : graph) {
            v.neighbors.sort((a, b) -> Integer.compare(a.id, b.id));
        }

        StringBuilder sb = new StringBuilder();

        bfs(graph[0], sb);

        System.out.println(sb.toString());
    }
}