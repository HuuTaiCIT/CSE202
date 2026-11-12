import java.util.*;

public class topoorder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<Integer>[] graph = new ArrayList[n];
        int[] inDegree = new int[n];

        for(int i =0 ; i< n ; i++){
            graph[i] = new ArrayList<>();
        }

        for(int i = 0 ; i< m ; i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph[u].add(v);
            inDegree[v]++;
        }

        // Kahn's algorithm for topological sorting , get indegree = 0  vertices and add them to the queue
        Queue<Integer> queue = new LinkedList<>();
        for(int i =0 ; i < n ;i++){
            if(inDegree[i] ==0){
                queue.add(i);
            }
        }
        StringBuilder sb = new StringBuilder();
        int count =0;
        while(!queue.isEmpty()){
            int u = queue.poll();

            if(count > 0){
                sb.append(" ");
            }
            sb.append(u);
            count++;

            for(int v : graph[u]){
                inDegree[v]--;
                if(inDegree[v] == 0){
                    queue.add(v);
                }
            }
        }
       System.out.println(count == n ? sb : "-1");
    }
}