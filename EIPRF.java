import java.util.*;

public class EIPRF {
    static class Vertex {
        int id;
        boolean visited;
        int parent = -1;
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();

        Vertex(int id) {
            this.id = id;
        }
    }

    static boolean dfs(Vertex current, ArrayList<Integer> cycle) {
        current.visited = true;

        for (Vertex next : current.adjacentVertices) {
            // Cạnh current -> 0 khép chu trình
            if (next.id == 0) {
                int vertex = current.id;

                while (vertex != 0) {
                    cycle.add(vertex);
                    vertex = graph[vertex].parent;
                }

                cycle.add(0);
                Collections.reverse(cycle);
                return true;
            }

            if (!next.visited) {
                next.parent = current.id;

                if (dfs(next, cycle)) {
                    return true;
                }
            }
        }

        return false;
    }

    static Vertex[] graph;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        graph = new Vertex[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new Vertex(i);
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            // Đồ thị có hướng: chỉ thêm u -> v
            graph[u].adjacentVertices.add(graph[v]);
        }

        ArrayList<Integer> cycle = new ArrayList<>();

        if (dfs(graph[0], cycle)) {
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < cycle.size(); i++) {
                if (i > 0) {
                    sb.append(' ');
                }
                sb.append(cycle.get(i));
            }

            System.out.println(sb);
        } else {
            System.out.println("-1");
        }
    }
}