import java.util.*;

public class dfstest {
    static class Vertex {
        final int id;
        final ArrayList<Vertex> adjacentVertices = new ArrayList<>();
        boolean visited;

        Vertex(int id) {
            this.id = id;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        Vertex[] graph = new Vertex[n];
        for (int i = 0; i < n; i++) graph[i] = new Vertex(i);

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph[u].adjacentVertices.add(graph[v]);
            graph[v].adjacentVertices.add(graph[u]);
        }
        for (Vertex v : graph) {
            v.adjacentVertices.sort(Comparator.comparingInt(next -> next.id));
        }
        dfs(graph[0]);
        System.out.println(sb.toString());
        
    }
    static StringBuilder sb = new StringBuilder();
    static void dfs(Vertex root){
            root.visited = true;
            sb.append(root.id).append(" ");

            for (Vertex v : root.adjacentVertices) {
                if(!v.visited){
                    dfs(v);
                }
            }
        }
}