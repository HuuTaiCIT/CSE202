import java.util.ArrayList;
import java.util.Scanner;

public class EICON {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt(); // số lượng đỉnh
        int m = sc.nextInt(); // số lượng cạnh
        int q = sc.nextInt();   // số lượng truy vấn

        Vertex[] graph = new Vertex[n + 1];

        for(int i =1 ; i <= n ; i++){ //chạy từ graph[1] đến graph[n]
            graph[i] = new Vertex(i);
        }


        for (int i = 0; i < m ; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph[v].neighbors.add(graph[u]); //đề bài yc ngược hướng v->u
        }

        StringBuilder sb = new StringBuilder();

        for(int i =0 ; i<q ;i++){
            int a= sc.nextInt();
            int b= sc.nextInt();

            if(graph[a].neighbors.contains(graph[b])){ //nếu graph[a] có neighbor là graph[b] thì in ra Y, ngược lại in ra N
                sb.append("Y\n");
            }else{
                sb.append("N\n");
        }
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