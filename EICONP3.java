
import java.util.ArrayList;
import java.util.Scanner;

public class EICONP3 {
    static class Vertex{
        int id ; 
        boolean visited;
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

    }
    static int countEdges ;
    static int dfs(Vertex root){
        root.visited = true;
        int size = 1;
        countEdges += root.adjacentVertices.size(); 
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
        Vertex [] graph = new Vertex[n];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph[u].adjacentVertices.add(graph[v]);
            graph[v].adjacentVertices.add(graph[u]);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < graph.length; i++) {
            
            if(!graph[i].visited){
                countEdges = 0;
                int size = dfs(graph[i]);
                sb.append(graph[i].id).append(" ")
                    .append(size).append(" ")
                        .append(countEdges/2).append("\n");
            }
        }
        System.out.println(sb);
    }
}
