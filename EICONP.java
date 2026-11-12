
import java.util.*;

public class EICONP {
    static StringBuilder sb = new StringBuilder();
    static class Vertex{
        int id ; 
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();
        boolean visited = false;
        public Vertex(int id) {
            this.id = id;
        }
    }
    static void dfs(Vertex root){
        root.visited = true;
        for (Vertex next : root.adjacentVertices) {
            if(!next.visited){
                dfs(next);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int m = sc.nextInt();

        Vertex [] graph = new Vertex[n];
        for (int i = 0; i < n ; i++) {
            graph[i] = new Vertex(i);
        }
        for (int i = 0; i < m ; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            
            graph[u].adjacentVertices.add(graph[v]);
            graph[v].adjacentVertices.add(graph[u]);
        }

        int count =0;
        for (int i = 0; i < n ; i++) {
            if(!graph[i].visited){
                count++;
                dfs(graph[i]);
            }
        }        
        sb.append(count).append("\n");
        System.out.println(sb);
    }
}
