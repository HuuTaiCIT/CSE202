
import java.util.*;

public class EI23241Q1 {
    static class Vertex{
        int id ;
        boolean visited = false;
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();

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
        int T = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        
        for (int t = 0; t <T ; t++) {
            int n = sc.nextInt();
            int m =sc.nextInt();
            Vertex []graph = new Vertex[n+1];
            for (int i = 1; i <=  n; i++) {
                graph[i] = new Vertex(i);
            }
            for (int i = 0; i < m; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                graph[u].adjacentVertices.add(graph[v]);
                graph[v].adjacentVertices.add(graph[u]);
            }
            // dfs(graph[1]); //de bai yeu cau N va M chay tu 1
            // boolean checkConected = true;
            int count =0;
            for (int i = 1; i <= n; i++) {
                if (!graph[i].visited) {
                    count++;
                    dfs(graph[i]);
                }
            }
            if (count == 1) {
                sb.append("YES\n");
            } 
            else {
                sb.append("NO\n");
            }
        }
        System.out.println(sb.toString());
    }
}
