package graphs;

import java.util.*;

public class Graph {

    private Map<String, List<String>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    // Add Vertex
    public void addVertex(String stock) {

        adjacencyList.putIfAbsent(
                stock,
                new ArrayList<>()
        );
    }

    // Add Edge
    public void addEdge(String source,
                        String destination) {

        adjacencyList.putIfAbsent(
                source,
                new ArrayList<>()
        );

        adjacencyList.putIfAbsent(
                destination,
                new ArrayList<>()
        );

        adjacencyList.get(source)
                .add(destination);

        adjacencyList.get(destination)
                .add(source);
    }

    // Display Graph
    public void displayGraph() {

        System.out.println(
                "\n===== MARKET NETWORK ====="
        );

        for (String stock :
                adjacencyList.keySet()) {

            System.out.print(
                    stock + " -> "
            );

            for (String neighbor :
                    adjacencyList.get(stock)) {

                System.out.print(
                        neighbor + " "
                );
            }

            System.out.println();
        }
    }

    // Getter
    public Map<String,
            List<String>> getAdjacencyList() {

        return adjacencyList;
    }
}