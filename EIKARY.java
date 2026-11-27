
import java.util.*;

public class EIKARY {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        Vertex [] graph = new Vertex[n];

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }

        for (int i = 0; i < graph.length -1; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph[u].adjacentVertices.add(graph[v]);
            graph[v].adjacentVertices.add(graph[u]);
        }

        boolean isKary = true;
        for (int i = 0; i < graph.length; i++) {
            int children;
            if(i ==0){
                children = graph[i].adjacentVertices.size(); 
            }else{
                children = graph[i].adjacentVertices.size() -1;
            }

            if(children>k){
                isKary = false;
                break;
            }
        }
        if(isKary == true){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }


    }
    static class Vertex{
        int id;
        ArrayList<Vertex>adjacentVertices = new ArrayList<>();
        boolean visited = false;
        public Vertex(int id) {
            this.id = id;
        }

    }
    static void bfs(Vertex root){
        root.visited = true;
        Queue<Vertex>queue = new ArrayDeque<>();
        queue.offer(root);
        
        while(!queue.isEmpty()){
            Vertex u = queue.poll();

            for (Vertex vertex : u.adjacentVertices) {
                if(!vertex.visited){
                    vertex.visited = true;
                    queue.offer(vertex);
                }
            }
        }
    }
}
