import java.util.ArrayList;
import java.util.Scanner;


public class EITRGROUP {
    static class Vertex{
    int id;
    int inDegree=0;
    int depth =1;
    ArrayList<Vertex> adjacentVertices = new ArrayList<>();
    boolean visited = false;

    Vertex(int id){
        this.id = id;
    }
    static void dfs(Vertex root){
        root.visited = true;
        for(Vertex next :root.adjacentVertices){
            if(!next.visited){
                next.depth = root.depth +1;
                dfs(next);
            }
        }
    }
}
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        Vertex[] graph = new Vertex[n];

        for(int i =0 ; i < n ; i++){
            graph[i] = new Vertex(i);

        }
        for(int i = 0 ; i<m; i ++){
            int u =sc.nextInt();
            int v = sc.nextInt();
            graph[u].adjacentVertices.add(graph[v]);
            graph[v].inDegree++;
        }
        //loop find parent node (inDegree =0) and call dfs to find depth of each node
        for(int i =0 ; i<n;i++){
            if(graph[i].inDegree ==0){
                Vertex.dfs(graph[i]);
            }
        }
        int maxDepth =0;
        for(int i = 0 ; i < n ;i++){
            maxDepth = Math.max(maxDepth, graph[i].depth);
        }
        System.out.println(maxDepth);
    }
}
