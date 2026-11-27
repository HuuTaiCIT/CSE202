
import java.util.ArrayList;
import java.util.Scanner;

public class EIMAXHTR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        graph = new Vertex[n];
        dist = new long[n];

        for (int i = 0; i < n ; i++) {
            graph[i] = new Vertex(i);    
        }

        for (int i = 0; i < n - 1; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            

            graph[u].adjacentVertices.add(graph[v]);
            graph[v].adjacentVertices.add(graph[u]);

        }
        dfs(graph[0]);

        int A = 0;
        for (int i = 0; i < n ; i++) {
            if(dist[i] > dist[A]){
                A = i;
            }
        }

        // Reset visited và dist
        for (int i = 0; i < n ; i++) {
            graph[i].visited = false ; 
            dist[i] = 0;
        }


        dfs(graph[A]);
        int B = 0;

        for (int i = 0; i < n ; i++) {
            if(dist[i] > dist[B]){
                B = i;
            }
        }
        System.out.println(Math.min(A,B)+" " + dist[B]);
    }
    static Vertex[] graph;
    static long[]dist;
    // static class Edge{
    //     int id , weight;
    //     Edge(int id ,int weight){
    //         this.id = id ;
    //         this.weight = weight;
    //     }
    // }
    static class Vertex{
        int id;
        boolean visited = false;
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

    }

    static void dfs(Vertex root){
        root.visited = true;
        for (Vertex v : root.adjacentVertices) {
            if(!graph[v.id].visited){
                dist[v.id] = dist[root.id] + 1;
                dfs(graph[v.id]);
            }
        }
    }

}
