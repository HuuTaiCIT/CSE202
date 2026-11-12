import java.util.ArrayList;
import java.util.Scanner;

public class EIUSUFBF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // số lượng đỉnh
        int m = sc.nextInt(); // số lượng cạnh
        int l = sc.nextInt(); // số lượng less 
        Vertex[] graph = new Vertex[n + 1];
        for(int i = 0; i < n; i++){
            graph[i] = new Vertex(i);
        }

        for(int i = 0; i < m ; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            if(!graph[u].neighbors.contains(graph[v])){
                graph[u].neighbors.add(graph[v]);
                graph[v].neighbors.add(graph[u]);
            }
        }

        StringBuilder sb = new StringBuilder();
        
        for(int i =0 ; i<n ; i++){
            graph[i].neighbors.sort((s1,s2)->Integer.compare(s1.id,s2.id)) ;
            sb.append(i);

            for(Vertex friend : graph[i].neighbors){
                if(friend.neighbors.size() < l){
                    sb.append(" ").append(friend.id);
                }
            }
            sb.append("\n");
        }
        System.out.print(sb.toString());
    }
    static class Vertex{
        int id;
        ArrayList<Vertex> neighbors = new ArrayList<>();
        public Vertex(int id) {
            this.id = id;
        }
        
    }
}
