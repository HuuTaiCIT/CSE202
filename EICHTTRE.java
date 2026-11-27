
import java.util.*;

public class EICHTTRE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int t = 0; t < T; t++) {
            int n =sc.nextInt();
            int m = sc.nextInt();
            Vertex [] graph = new Vertex[n];

            for (int i = 0; i < graph.length; i++) {
                graph[i] = new Vertex(i);
            }
            
            for (int i = 0; i < m ; i++) {
                int u =sc.nextInt();
                int v =sc.nextInt();
                graph[u].adjacentVertices.add(graph[v]);
                graph[v].adjacentVertices.add(graph[u]);
            }

            if(m != n-1){
                sb.append("NO\n");
            }else{
                int count = bfs(graph[0]);
                
                if(count ==n){
                    sb.append("YES\n");
                }
                else{
                    sb.append("NO\n");
                }
            }
        }
        System.out.println(sb);
    }
    static class Vertex{
        int id ;
        boolean visited = false;
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();
        public Vertex(int id) {
            this.id = id;
        }

    }
    static StringBuilder sb = new StringBuilder();
    static int bfs(Vertex root){
        Queue<Vertex>queue = new ArrayDeque<>();
        root.visited = true;
        queue.offer(root);
        int count = 0;


        while(!queue.isEmpty()){
            Vertex u = queue.poll();
            // sb.append(u.id).append(" ");
            count++;
            for (Vertex v : u.adjacentVertices) {
                if(!v.visited){
                    v.visited = true;
                    queue.offer(v);
                }
            }
        }
        return count;
    }

}
