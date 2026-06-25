package graphs;

import java.util.*;

public class TopologicalSort {

    private int vertices;

    private List<List<Integer>> graph;

    public TopologicalSort(int vertices) {

        this.vertices = vertices;

        graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {

            graph.add(new ArrayList<>());
        }
    }

    public void addEdge(int source,
                        int destination) {

        graph.get(source)
                .add(destination);
    }

    private void dfs(int vertex,
                     boolean[] visited,
                     Stack<Integer> stack) {

        visited[vertex] = true;

        for (int neighbor :
                graph.get(vertex)) {

            if (!visited[neighbor]) {

                dfs(
                        neighbor,
                        visited,
                        stack
                );
            }
        }

        stack.push(vertex);
    }

    public void sort() {

        Stack<Integer> stack =
                new Stack<>();

        boolean[] visited =
                new boolean[vertices];

        for (int i = 0;
             i < vertices;
             i++) {

            if (!visited[i]) {

                dfs(
                        i,
                        visited,
                        stack
                );
            }
        }

        System.out.println(
                "\n===== TOPOLOGICAL ORDER ====="
        );

        while (!stack.isEmpty()) {

            System.out.print(
                    stack.pop() + " "
            );
        }

        System.out.println();
    }
}