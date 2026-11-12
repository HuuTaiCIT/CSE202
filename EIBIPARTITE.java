import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class EIBIPARTITE {
    static class Vertex{
        int color =0; //chua check -> =0
        ArrayList<Vertex> adjacentVertices = new ArrayList<>();
    }
    static boolean bfs(Vertex start){
        Queue<Vertex> queue = new LinkedList<>();
        start.color = 1;
        queue.add(start); // add start vertex to queue
        while(!queue.isEmpty()){//neu queue khong rong
            Vertex u = queue.poll(); //lay ra phan tu dau tien cua queue
            //goi vong lap for each check cac dinh ke cua u 
            for(Vertex v : u.adjacentVertices){
                if(v.color == 0){ //neu chua check
                    v.color = -u.color; //gan mau cho v la mau nguoc lai cua u
                    queue.add(v); //add v vao queue
                }
                else if(v.color == u.color){ //neu v da co mau giong u thi do khong phai do thi 2 phan
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i = 0 ; i < t ; i++){
            int n = sc.nextInt();
            int m = sc.nextInt();
            Vertex[] graph = new Vertex[n];
            for(int j =0 ; j < n ; j++){
                graph[j] = new Vertex();
            }

            //undirected graph
            for(int j =0 ; j < m ; j++){
                int u = sc.nextInt();
                int v = sc.nextInt();
                graph[v].adjacentVertices.add(graph[u]);
                graph[u].adjacentVertices.add(graph[v]);
            }
            boolean isBipartite = true;

            //kiem tra do thi co phai do thi 2 phan hay khong 
            // neu chia lam 2 phan va u co cung mau thi do khong phai do thi 2 phan
            for(int j =  0 ; j < n ; j++){
                if(graph[j].color == 0){ //neu chua check
                    if(!bfs(graph[j])){
                        isBipartite = false;
                        break;
                    }
                }
            }
            if(isBipartite){
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
        }
    }
}
