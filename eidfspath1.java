
import java.util.*;

public class eidfspath1 {
    static class Vertex {
        int id;
        boolean visited = false;
        int parent = -1;
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();

        public Vertex(int id) {
            this.id = id;
        }
    }
    public static void dfs(Vertex root){
        root.visited = true;
        root.adjacentVertices.sort(
            (a, b) -> Integer.compare(a.id, b.id) //sort adjacent vertices by id in ascending order
        );
        for (Vertex next : root.adjacentVertices) {
            if(!next.visited){
                next.parent = root.id;
                dfs(next);
            }
        }
    }
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int queries = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        Vertex[] graph = new Vertex[n];
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new Vertex(i);
        }

        for (int i = 0; i <  m ; i++) {
            int u =sc.nextInt();
            int v = sc.nextInt();
            graph[u].adjacentVertices.add(graph[v]);
        }

        dfs(graph[0]);
        
        for (int i = 0; i < queries; i++) {
            int x = sc.nextInt();

            if(!graph[x].visited){
                sb.append("-1 \n");
            }else{
                ArrayList<Integer> path = new ArrayList<>();
                int current = x;
                while(current != -1){ //neu khac -1 thi add vao path va di len parent
                    path.add(current);
                    current = graph[current].parent;
                }
                // System.out.println("Truoc khi reverse "+ path);
                Collections.reverse(path); //reverse path de in tu goc den x
                for (int j = 0; j < path.size(); j++) {
                    sb.append(path.get(j)).append(" "); //in ra path
                }
                sb.append("\n");
            }
        }
        System.out.print(sb.toString());
    }
}
