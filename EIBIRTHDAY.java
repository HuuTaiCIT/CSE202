import java.util.*;

public class EIBIRTHDAY {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int d = sc.nextInt();
        int k = sc.nextInt();

        Vertex[] graph = new Vertex[n ];

        for(int i =0 ; i< n ; i++){ 
            int birthday = sc.nextInt();
            graph[i] = new Vertex(i, birthday);
        }


        for(int i = 0 ; i< m ; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            if(!graph[u].neighbors.contains(graph[v])){
                graph[u].neighbors.add(graph[v]);
                graph[v].neighbors.add(graph[u]);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
        int count = 0;

        for (Vertex friend : graph[i].neighbors) {
            if ((friend.birthday - d + 365) % 365 <= k) {
                count++;
            }
            
        }
		sb.append(count).append(" ");
        }
        

        System.out.print(sb.toString());
        }
    }


    
    class Vertex{
        int id;
        int birthday;
        ArrayList<Vertex> neighbors = new ArrayList<>();
        public Vertex(int id , int birthday) {
            this.id = id;
            this.birthday = birthday;
        }
        
    }