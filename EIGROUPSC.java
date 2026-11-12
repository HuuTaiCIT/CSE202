import java.util.*;

public class EIGROUPSC {
    static class Vertex {
        int id;
        double score;
        boolean visited;
        ArrayList<Vertex> neighbors = new ArrayList<>();

        Vertex(int id, double score) {
            this.id = id;
            this.score = score;
        }
    }

    static String bfs(Vertex start) {
        Queue<Vertex> queue = new ArrayDeque<>();
        double highest = start.score;
        double lowest = start.score;

        start.visited = true;
        queue.offer(start);

        while (!queue.isEmpty()) {
            Vertex u = queue.poll();

            highest = Math.max(highest, u.score);
            lowest = Math.min(lowest, u.score);

            for (Vertex v : u.neighbors) {
                if (!v.visited) {
                    v.visited = true;
                    queue.offer(v);
                }
            }
        }

        return highest + " " + lowest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        int n = sc.nextInt();
        int m = sc.nextInt();

        Vertex[] graph = new Vertex[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new Vertex(i, sc.nextDouble());
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph[u].neighbors.add(graph[v]);
            graph[v].neighbors.add(graph[u]);
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (!graph[i].visited) {
                sb.append(bfs(graph[i])).append('\n');
            }
        }

        System.out.print(sb);
        sc.close();
    }
}