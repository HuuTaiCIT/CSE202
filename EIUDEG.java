import java.util.Scanner;

public class EIUDEG {
    public static void main(String[] args) {
        // Main method implementation
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // số lượng đỉnh
        int m = sc.nextInt(); // số lượng cạnh
        int deg[] = new int[n+1];

        for(int i = 0 ; i < m ;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();
            deg[u]++;
            deg[v]++;
        }

        StringBuilder sb = new StringBuilder();

        // In ra số bậc của từng đỉnh từ 1 đến n
        for(int i = 1 ; i <= n ; i++){
            sb.append(deg[i]).append(" ");
        }
        System.out.print(sb.toString());
    }
}
