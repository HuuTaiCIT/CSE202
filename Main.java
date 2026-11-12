import java.util.*;

public class Main {
    static class Vertex {
        int id, value;
        int group = -1;
        ArrayList<Vertex> neighbors = new ArrayList<>();

        Vertex(int id, int value) {
            this.id = id;
            this.value = value;
        }
    }

    static int bfs(Vertex start, int groupId) {
        Queue<Vertex> queue = new ArrayDeque<>();
        int size = 0;

        start.group = groupId;
        queue.offer(start);

        while (!queue.isEmpty()) {
            Vertex u = queue.poll();
            size++;

            for (Vertex v : u.neighbors) {
                if (v.group == -1 && v.value == start.value) {
                    v.group = groupId;
                    queue.offer(v);
                }
            }
        }

        return size;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        Vertex[] graph = new Vertex[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new Vertex(i, sc.nextInt());
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph[u].neighbors.add(graph[v]);
            graph[v].neighbors.add(graph[u]);
        }

        int groupId = 0;
        int bestGroup = -1;
        int bestSize = 0;

        for (Vertex v : graph) {
            if (v.group == -1) {
                int size = bfs(v, groupId);

                if (size > bestSize) {
                    bestSize = size;
                    bestGroup = groupId;
                }
                groupId++;
            }
        }

        StringBuilder answer = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (graph[i].group == bestGroup) {
                if (answer.length() > 0) answer.append(' ');
                answer.append(i);
            }
        }

        System.out.println(answer);
        sc.close();
    }
}