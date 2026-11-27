import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Scanner;

public class bfstest {
    static class Vertex{
        int id;
        boolean visited;
        ArrayList<Vertex>adjacentVertices = new ArrayList<>();
        public Vertex(int id) {
            this.id = id;
        }
    }
    static StringBuilder sb = new StringBuilder();
    static void bfs(Vertex root){
        root.visited = true;
        ArrayDeque<Vertex>queue = new ArrayDeque<>();
        queue.offer(root);

        while(!queue.isEmpty()){
            Vertex u = queue.poll();
            sb.append(u.id).append(" ");
            for (Vertex vertex : u.adjacentVertices) {
                if(!vertex.visited){
                    vertex.visited = true;
                    queue.offer(vertex);
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m =sc.nextInt();

        Vertex [] graph = new Vertex[n];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }

        for (int i = 0; i < m ; i++) {
            int u =sc.nextInt();
            int v = sc.nextInt();

            graph[u].adjacentVertices.add(graph[v]);
            graph[v].adjacentVertices.add(graph[u]);
        }

        for (Vertex vertex : graph) {
            vertex.adjacentVertices.sort((s1,s2)->Integer.compare(s1.id, s2.id));
        }

        bfs(graph[0]);
        System.out.println(sb);
    }
}
