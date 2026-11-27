import java.util.*;

public class EIUBFS1 {
    static class Vertex{
        int id;
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();
        boolean visited = false;

        public Vertex(int id) {
            this.id = id;
        }
    }
    static StringBuilder sb = new StringBuilder();
    static void bfs(Vertex root){
        Queue<Vertex> queue = new ArrayDeque<>();
        root.visited = true;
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
        int m = sc.nextInt();
        Vertex [] graph = new Vertex[n];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }

        for (int i = 0; i <  m ; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph[u].adjacentVertices.add(graph[v]);
        }
        for(Vertex vertex : graph) {
            vertex.adjacentVertices
            .sort((a, b) -> Integer.compare(a.id, b.id));

            }
        bfs(graph[0]);
        System.out.println(sb);

    }

}