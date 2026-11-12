
import java.util.ArrayList;
import java.util.Scanner;

public class EIFACEBOOK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        Vertex[] graph = new Vertex[n + 1];

        for(int i =1 ; i<=n ; i++){
            String gender = sc.next();
            graph[i] = new Vertex(gender);
        }
        for(int i = 0 ; i<m ; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            if(!graph[u].neighbors.contains(graph[v])){
                graph[u].neighbors.add(graph[v]);
                graph[v].neighbors.add(graph[u]);
            }
        }
        for(int i =1 ; i<=n ; i++){
            int count =0;
            for(Vertex neighbor : graph[i].neighbors){
                if(!graph[i].gender.equals(neighbor.gender)){
                    count++;
                }
            }
            sb.append(count).append(" ");
        }
        System.out.println(sb.toString());
        
    }
    static class Vertex{
        // int id;
        String gender;
        ArrayList<Vertex> neighbors = new ArrayList<>();
        public Vertex( String gender) {
            // this.id = id;
            this.gender = gender;
        }
        
    }
}