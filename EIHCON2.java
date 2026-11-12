
import java.util.*;


public class EIHCON2 {

    static boolean hasEdge(Vertex[]graph , int u , int v , int x , int y){
        return graph[u].edges.contains(v) && !(u == x && v == y);
    }

    static boolean check(Vertex[] graph, int a, int b, int x, int y){
        if (a == b) return true;
        if(hasEdge(graph, a, b, x, y)) return true;
        for(Vertex c : graph[a].neighbors){
            if(hasEdge(graph, a , c.id, x, y) && hasEdge(graph, c.id, b, x, y)){
                return true;
        }
    }
        return false;
        
    }
    public static void main(String[] args) {
        // Main method implementation
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // số lượng đỉnh
        int m = sc.nextInt(); // số lượng cạnh
        int queries = sc.nextInt(); // số lượng truy vấn

        Vertex[] graph = new Vertex[n + 1];
        for(int i =1 ; i<=n ; i++){
            graph[i] = new Vertex(i);
        }

        for(int i =0 ; i < m ; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            if(!graph[u].neighbors.contains(graph[v])){
                graph[u].neighbors.add(graph[v]);
                graph[u].edges.add(v);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < queries; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();
            sb.append(check(graph, a, b, x, y) ? "Yes\n" : "No\n");
        }
        System.out.print(sb.toString());
    }
    static class Vertex{
        int id;
        ArrayList<Vertex> neighbors = new ArrayList<>();
        HashSet<Integer> edges = new HashSet<>();
        public Vertex(int id) {
            this.id = id;
        }
        
    }
}
