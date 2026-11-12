
import java.util.*;

public class EICONP1 {
    static class Vertex{
        int id;
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();
        public boolean visited;

        public Vertex(int id) {
            this.id = id;
        }

    }
    static int dfs(Vertex root)
    {
        root.visited = true;
        int size = 1;
        for (Vertex next : root.adjacentVertices) {
            if(!next.visited){
                size += dfs(next);
            }
        }
        return size;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        Vertex[] graph = new Vertex[n];
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }
        for (int i = 0; i < m ; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph[u].adjacentVertices.add(graph[v]);
            graph[v].adjacentVertices.add(graph[u]);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < graph.length; i++) {
            if(!graph[i].visited){
                int size = dfs(graph[i]);
                sb.append(graph[i].id).append(" ").append(size).append("\n");
            }
        }
        System.out.println(sb);
    }
}
