package graphs;

import java.util.*;

public class BFS {

    private Graph graph;

    public BFS(Graph graph) {
        this.graph = graph;
    }

    public void traverse(String startVertex) {

        Map<String, List<String>> adjList =
                graph.getAdjacencyList();

        Set<String> visited =
                new HashSet<>();

        Queue<String> queue =
                new LinkedList<>();

        visited.add(startVertex);
        queue.add(startVertex);

        System.out.println(
                "\n===== BFS Traversal ====="
        );

        while (!queue.isEmpty()) {

            String current =
                    queue.poll();

            System.out.print(
                    current + " "
            );

            for (String neighbor :
                    adjList.getOrDefault(
                            current,
                            new ArrayList<>())) {

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        System.out.println();
    }
}