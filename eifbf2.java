import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Scanner;

public class eifbf2 {
    static class Vertex {
        int id;
        boolean male;
        boolean visited;
        ArrayList<Vertex> neighbors = new ArrayList<>();

        Vertex(int id, boolean male) {
            this.id = id;
            this.male = male;
        }
    }

    static void dfs(Vertex start, int[] maleCount, int[] femaleCount) {
        Deque<Vertex> stack = new ArrayDeque<>();
        ArrayList<Vertex> component = new ArrayList<>();

        start.visited = true;
        stack.push(start);

        int males = 0;
        int females = 0;

        while (!stack.isEmpty()) {
            Vertex current = stack.pop();
            component.add(current);

            if (current.male) {
                males++;
            } else {
                females++;
            }

            for (Vertex next : current.neighbors) {
                if (!next.visited) {
                    next.visited = true;
                    stack.push(next);
                }
            }
        }

        // Gán số đếm của thành phần cho từng đỉnh trong thành phần đó.
        for (Vertex vertex : component) {
            maleCount[vertex.id] = males;
            femaleCount[vertex.id] = females;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        Vertex[] graph = new Vertex[n + 1];

        for (int i = 1; i <= n; i++) {
            String gender = sc.next();
            graph[i] = new Vertex(i, gender.equals("Nam"));
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph[u].neighbors.add(graph[v]);
            graph[v].neighbors.add(graph[u]);
        }

        int[] maleCount = new int[n + 1];
        int[] femaleCount = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            if (!graph[i].visited) {
                dfs(graph[i], maleCount, femaleCount);
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= n; i++) {
            sb.append(i).append(' ')
              .append(maleCount[i]).append(' ')
              .append(femaleCount[i]).append('\n');
        }

        System.out.print(sb);
    }
}