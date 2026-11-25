
import java.util.*;

public class EIUBFS1 {
    static StringBuilder sb = new StringBuilder();

    static class Vertex {
        int id;
        boolean visited = false;
        ArrayList<Vertex> neighbors = new ArrayList<>();

        Vertex(int id) {
            this.id = id;
        }
    }

    static void bfs(Vertex start) {
        Queue<Vertex> queue = new ArrayDeque<>();

        start.visited = true;
        queue.offer(start);

        while (!queue.isEmpty()) {
            Vertex u = queue.poll();

            sb.append(u.id).append(" ");

            for (Vertex v : u.neighbors) {
                if (!v.visited) {
                    v.visited = true;
                    queue.offer(v);
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        Vertex[] graph = new Vertex[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new Vertex(i);
        }

        // Đồ thị có hướng
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph[u].neighbors.add(graph[v]);
        }

        // Sắp xếp các đỉnh kề tăng dần
        for (Vertex v : graph) {
            v.neighbors.sort(
                (a, b) -> Integer.compare(a.id, b.id)
            );
        }

        bfs(graph[0]);

        System.out.println(sb);
        sc.close();
    }
}
