package graphs;

import java.util.*;

public class DFS {

    private Graph graph;

    public DFS(Graph graph) {
        this.graph = graph;
    }

    public void traverse(String startVertex) {

        Map<String, List<String>> adjList =
                graph.getAdjacencyList();

        Set<String> visited =
                new HashSet<>();

        System.out.println(
                "\n===== DFS Traversal ====="
        );

        dfsUtil(
                startVertex,
                visited,
                adjList
        );

        System.out.println();
    }

    private void dfsUtil(String current,
                         Set<String> visited,
                         Map<String,
                                 List<String>> adjList) {

        visited.add(current);

        System.out.print(
                current + " "
        );

        for (String neighbor :
                adjList.getOrDefault(
                        current,
                        new ArrayList<>())) {

            if (!visited.contains(neighbor)) {

                dfsUtil(
                        neighbor,
                        visited,
                        adjList
                );
            }
        }
    }
}