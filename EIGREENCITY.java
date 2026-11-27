
import java.util.ArrayList;
import java.util.Scanner;

public class EIGREENCITY {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int m =sc.nextInt();
        trees = new long[n];

        Vertex[]graph = new Vertex[n];
        for (int i = 0; i < n ; i++) {
            graph[i] = new Vertex(i);
        }
        int root = m ;
        for (int i = 0; i < n-1  ; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            graph[a].adjacentVertices.add(graph[b]);
            // graph[b].adjacentVertices.add(graph[a]);
        }
        int leafCount = 0;

        for (int i = 0; i < n; i++) {
            if (graph[i].adjacentVertices.isEmpty()) { //neu graph[i] khong co nut con -> no la nut la
                leafCount++;
            }
        }

                
        for (int i = 0; i < leafCount; i++) {
            int u = sc.nextInt();
            int q = sc.nextInt();

            trees[u] = q;
        }
        dfs(graph[root]);

        for (int i = 0; i < n; i++) {
            System.out.println(i + " " +trees[i]);
        }
    }
    static long[] trees ;
    static class Vertex {
        int id ;
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();
        boolean visited = false ;

        public Vertex(int id) {
            this.id = id;
        }

    }
    static void dfs(Vertex root){
        root.visited = true;
        for (Vertex v : root.adjacentVertices) {
            if(!v.visited){
                dfs(v);
                trees[root.id] += trees[v.id]; //lay id cua re cay trong mang cay + them gia tri con di kem theo trong mang trees
            }
        }
    }
}
