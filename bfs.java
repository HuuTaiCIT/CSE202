import java.io.*;
import java.util.*;

public class bfs {
    static class Vertex {
        int id;
        boolean visited;
        ArrayList<Vertex> neighbors = new ArrayList<>();

        Vertex(int id) {
            this.id = id;
        }
    }

    static class Graph {
        Vertex[] vertices;

        Graph(int n) {
            vertices = new Vertex[n];
            for (int i = 0; i < n; i++) {
                vertices[i] = new Vertex(i);
            }
        }

        // Đồ thị có hướng: chỉ thêm cạnh u -> v
        void addEdge(int u, int v) {
            vertices[u].neighbors.add(vertices[v]);
        }

        String bfs(int start) {
            for (Vertex v : vertices) {
                v.neighbors.sort(Comparator.comparingInt(x -> x.id));
            }

            Queue<Vertex> queue = new ArrayDeque<>();
            StringBuilder sb = new StringBuilder();

            vertices[start].visited = true;
            queue.add(vertices[start]);

            while (!queue.isEmpty()) {
                Vertex u = queue.remove();

                if (sb.length() > 0) sb.append(' ');
                sb.append(u.id);

                for (Vertex v : u.neighbors) {
                    if (!v.visited) {
                        v.visited = true;
                        queue.add(v);
                    }
                }
            }

            return sb.toString();
        }
    }

    static class FastScanner {
        InputStream in = System.in;
        byte[] buffer = new byte[1 << 16];
        int pos = 0, size = 0;

        int read() throws IOException {
            if (pos >= size) {
                size = in.read(buffer);
                pos = 0;
                if (size == -1) return -1;
            }
            return buffer[pos++];
        }

        int nextInt() throws IOException {
            int c;
            do {
                c = read();
            } while (c <= ' ' && c != -1);

            int x = 0;
            while (c > ' ') {
                x = x * 10 + c - '0';
                c = read();
            }
            return x;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner();
        int n = fs.nextInt();
        int m = fs.nextInt();

        Graph graph = new Graph(n);

        for (int i = 0; i < m; i++) {
            int u = fs.nextInt();
            int v = fs.nextInt();
            graph.addEdge(u, v);
        }

        System.out.println(graph.bfs(0));
    }
}