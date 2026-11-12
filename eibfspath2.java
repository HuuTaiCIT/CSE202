import java.util.*;

public class eibfspath2 {
    static class Vertex {
        int id;
        boolean visited;
        int parent = -1;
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
            Vertex current = queue.poll();

            for (Vertex next : current.neighbors) {
                if (!next.visited) {
                    next.visited = true;
                    next.parent = current.id;
                    queue.offer(next);
                }
            }
        }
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

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            // Đồ thị vô hướng: thêm cạnh theo cả hai chiều
            graph[u].neighbors.add(graph[v]);
            graph[v].neighbors.add(graph[u]);
        }

        // Ưu tiên thăm đỉnh có số nhỏ hơn
        for (Vertex vertex : graph) {
            vertex.neighbors.sort((a, b) -> Integer.compare(a.id, b.id));
        }

        bfs(graph[0]);

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < q; i++) {
            int x = sc.nextInt();

            if (!graph[x].visited) {
                sb.append("-1\n");
                continue;
            }

            ArrayList<Integer> path = new ArrayList<>();
            int current = x;

            while (current != -1) {
                path.add(current);

                if (current == 0) {
                    break;
                }

                current = graph[current].parent;
            }

            // In đường đi từ 0 đến x bằng dấu ->
            for (int j = path.size() - 1; j >= 0; j--) {
                if (j < path.size() - 1) {
                    sb.append("->");
                }
                sb.append(path.get(j));
            }
            sb.append('\n');
        }

        System.out.print(sb);
    }
}