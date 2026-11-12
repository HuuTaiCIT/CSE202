import java.util.*;

public class EIFBF {
    static class Vertex{
        int id;
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();
        String gender ;
        boolean visited = false;

        public Vertex(String gender, int id) {
            this.gender = gender;
            this.id = id;
        }
    }
    static int[] bfs(Vertex start){
        Queue<Vertex> queue = new ArrayDeque<>();
        queue.add(start);
        start.visited = true;

        int representativeVertex = start.id; //dinh dai dien cua nhom
        int maleCount = 0;
        int femaleCount = 0;

        while(!queue.isEmpty()){
            Vertex u = queue.poll();

            representativeVertex = Math.max(representativeVertex, u.id); //cap nhat dinh dai dien 
                                                                        // cua nhom (lay id lon nhat)
            if(u.gender.equals("Nam")){
                maleCount++;
            }else{
                femaleCount++;
            }
            //duyet cac dinh ke cua u , neu chua duyet thi add vao queue va danh dau da duyet
            for(Vertex v : u.adjacentVertices){
                if(!v.visited){
                    v.visited = true;
                    queue.add(v);
                }
            }
        }
        return new int[]{representativeVertex, maleCount, femaleCount}; //return du 3 bien

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        Vertex[] graph = new Vertex[n+1];

        for(int i = 1 ; i <= n ; i ++){
            String gender = sc.next();
            graph[i] = new Vertex(gender, i);
        }

        //xu ly input m (edges)
        for(int i = 0 ; i < m ; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph[u].adjacentVertices.add(graph[v]);
            graph[v].adjacentVertices.add(graph[u]);
        }
        ArrayList<int[]> connectedComponents = new ArrayList<>(); //luu tru cac nhom ton tai ben trong mang [representativeVertex, maleCount, femaleCount]

        for(int i = 1 ; i <= n ; i++){
            if(!graph[i].visited){
                connectedComponents.add(bfs(graph[i])); //neu chua duye t thi goi bfs va add vao list thanh phan lien thong
            }
        }
        connectedComponents.sort((a, b) -> Integer.compare(a[0], b[0])); //sap xep cac nhom theo representativeVertex (id lon nhat cua nhom)
        StringBuilder sb = new StringBuilder();
        for(int [] connectedComponent : connectedComponents){
            sb.append(connectedComponent[0]).append(" ")
            .append(connectedComponent[1]).append(" ")
            .append(connectedComponent[2]).append("\n");
        }
        System.out.print(sb);
    }
}
