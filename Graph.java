import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Graph {
    static void dfs(List<List<Integer>> graph, int vertex, boolean[] visited) {
        visited[vertex] = true;
        System.out.print(vertex + " ");
        for (int i : graph.get(vertex)) {
            if (!visited[i]) {
                dfs(graph, i, visited);
            }
        }
    }

    static void bfs(List<List<Integer>> graph, int vertex, boolean[] visited) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(vertex);
        visited[vertex] = true;
        while (!queue.isEmpty()) {
            int currentVertex = queue.poll();
            System.out.print(currentVertex + " ");
            for (int i : graph.get(currentVertex)) {
                if (!visited[i]) {
                    visited[i] = true;
                    queue.add(i);
                }
            }
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> graph = new ArrayList();
        int V = 4;
        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList());
        }

        graph.get(0).add(1);
        graph.get(0).add(3);
        graph.get(1).add(0);
        graph.get(1).add(2);
        graph.get(2).add(1);
        graph.get(2).add(3);
        graph.get(3).add(0);
        graph.get(3).add(2);
        boolean[] visited = new boolean[V];
        // dfs(graph, 0, visited);
        System.out.println();
        bfs(graph, 0, visited);

        // for (int i = 0; i < graph.size(); i++) {
        // System.out.println("Adjacency list of vertex " + i);
        // for (int j : graph.get(i)) {
        // System.out.print(j + " ");
        // }
        // System.out.println();
        // }
    }

}
