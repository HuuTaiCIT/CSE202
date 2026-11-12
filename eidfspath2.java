
import java.util.ArrayList;
import java.util.Scanner;

public class eidfspath2 {
    static class Vertex {
        int id ; 
        boolean visited = false;
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();
        int parent = -1;

        public Vertex(int id) {
            this.id = id;
        }
        static void dfs(Vertex root){
            root.visited = true;
            root.adjacentVertices.sort((s1, s2) -> Integer.compare(s1.id, s2.id));
            for (Vertex next : root.adjacentVertices) {
                if(!next.visited){
                    next.parent = root.id;
                    dfs(next);
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int q = sc.nextInt();

        Vertex[] graph = new Vertex[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new Vertex(i);
        }

        for(int i = 0; i < m; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph[u].adjacentVertices.add(graph[v]);
            graph[v].adjacentVertices.add(graph[u]);
        }

        Vertex.dfs(graph[0]);
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < q; i++) {
            int x = sc.nextInt();
            if(x != 0 && graph[x].parent == -1){
                sb.append("-1\n");
                continue;
            }
            ArrayList<Integer> path = new ArrayList<>();
            int current = x;
            while(current != -1){
                path.add(current);
                if(current ==0){
                    break;
                }    
                current = graph[current].parent;
            }
        for(int j = path.size() -1 ; j >= 0 ; j --){
            if (j < path.size() - 1) {
                sb.append(' ');
        }
            sb.append(path.get(j));
        }
        sb.append("\n");
        
        }
        System.out.println(sb.toString());
        
    }
}
