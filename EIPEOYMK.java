import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Scanner;

public class EIPEOYMK {
    static class Vertex{
        int id ;
        //boolean visited;
        int dist = -1;
        ArrayList<Vertex> neighbors = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }

    }
    static void bfs(Vertex start){
        Queue<Vertex> queue = new ArrayDeque<>();
        start.dist = 0;
        queue.offer(start);
        while(!queue.isEmpty()){
            Vertex u = queue.poll();
            for (Vertex vertex : u.neighbors) {
                if(vertex.dist == -1){
                    vertex.dist = u.dist +1;
                    queue.offer(vertex);
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        int n =sc.nextInt();
        int m = sc.nextInt();

        Vertex[] graph = new Vertex[n];
        for (int i = 0; i < n ; i++) {
            graph[i] = new Vertex(i);
        }
        for (int i = 0; i <  m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            
            graph[u].neighbors.add(graph[v]);
            graph[v].neighbors.add(graph[u]);
        }
        int u = sc.nextInt();
        bfs(graph[u]);
        ArrayList<Integer>[] level = new ArrayList[n];
        for (int i = 0; i < n ; i++) {
            level[i] = new ArrayList<>();
        }
        for (int i = 0; i < n ; i++) {
            if(graph[i].dist != -1){
                level[graph[i].dist].add(i);
            }
        }
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            int k =sc.nextInt();
            if(level[k].isEmpty()){
                sb.append("-1");
            } else{
                for (int j = 0; j < level[k].size(); j++) {
                    if (j > 0) {
                        sb.append(' ');
    }
    sb.append(level[k].get(j));
}
            }
            sb.append("\n");
        }
        System.out.println(sb.toString());
    }
}
