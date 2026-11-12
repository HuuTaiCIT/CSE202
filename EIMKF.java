import java.util.ArrayList;
import java.util.Scanner;

public class EIMKF {
    static class Vertex{
        int id;
        ArrayList<Vertex> neighbors = new ArrayList<>();
        public Vertex(int id) {
            this.id = id;
        }
        
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        Vertex[] graph = new Vertex[n];

        for(int i = 0 ; i < n ; i++){
            graph[i] = new Vertex(i);
        }

        for(int i = 0 ; i < m ; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            if(!graph[u].neighbors.contains(graph[v])){
                graph[u].neighbors.add(graph[v]);
            }
            if(!graph[v].neighbors.contains(graph[u])){
                graph[v].neighbors.add(graph[u]);
            }
            
        }
        StringBuilder sb = new StringBuilder();
        
        for(int i = 0 ; i < n ; i++){
            graph[i].neighbors.sort((a, b) -> Integer.compare(a.id, b.id));
            sb.append(i).append(" ").append(graph[i].neighbors.size());
            for(Vertex friend : graph[i].neighbors){
                sb.append(" ").append(friend.id);
            }
            sb.append("\n");
        }
        System.out.print(sb.toString());

    }
    
}
