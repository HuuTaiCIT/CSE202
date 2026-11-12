import java.io.*;
import java.util.*;

public class EIFOLTRE {
    static class Vertex {
        String name;
        ArrayList<Vertex> neighbors = new ArrayList<>();
        boolean visited;
        int depth;

        Vertex(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        HashMap<String, Vertex> graph = new HashMap<>();

        for (int i = 0; i < n - 1; i++) {
            String a = sc.next();
            String b = sc.next();

            graph.putIfAbsent(a, new Vertex(a));
            graph.putIfAbsent(b, new Vertex(b));

            Vertex u = graph.get(a);
            Vertex v = graph.get(b);
            u.neighbors.add(v);
            v.neighbors.add(u);
        }

        String rootName = sc.next();
        graph.putIfAbsent(rootName, new Vertex(rootName));
        Vertex root = graph.get(rootName);

        for (Vertex v : graph.values()) {
            v.neighbors.sort((a, b) -> a.name.compareToIgnoreCase(b.name));
        }

        // Dùng ngăn xếp để DFS, tránh đệ quy quá sâu.
        ArrayDeque<Vertex> stack = new ArrayDeque<>();
        BufferedWriter out =
            new BufferedWriter(new OutputStreamWriter(System.out));

        root.visited = true;
        stack.push(root);

        while (!stack.isEmpty()) {
            Vertex u = stack.pop();

            for (int i = 0; i < 1 + 3 * u.depth; i++) {
                out.write('-');
            }
            out.write(u.name);
            out.newLine();

            // Ngăn xếp lấy phần tử thêm sau ra trước,
            // nên thêm hàng xóm theo thứ tự ngược.
            for (int i = u.neighbors.size() - 1; i >= 0; i--) {
                Vertex v = u.neighbors.get(i);
                if (!v.visited) {
                    v.visited = true;
                    v.depth = u.depth + 1;
                    stack.push(v);
                }
            }
        }

        out.flush();
        sc.close();
    }
}