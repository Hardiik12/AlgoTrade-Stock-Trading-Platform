package graphs;

import java.util.*;

public class Dijkstra {

    static class Edge {

        String destination;
        int weight;

        Edge(String destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    private Map<String, List<Edge>> graph;

    public Dijkstra() {
        graph = new HashMap<>();
    }

    // Add Edge
    public void addEdge(String source,
                        String destination,
                        int weight) {

        graph.putIfAbsent(
                source,
                new ArrayList<>()
        );

        graph.putIfAbsent(
                destination,
                new ArrayList<>()
        );

        graph.get(source)
                .add(
                        new Edge(
                                destination,
                                weight
                        )
                );
    }

    // Shortest Path
    public void shortestPath(String source) {

        Map<String, Integer> distance =
                new HashMap<>();

        PriorityQueue<Node> pq =
                new PriorityQueue<>();

        for (String vertex :
                graph.keySet()) {

            distance.put(
                    vertex,
                    Integer.MAX_VALUE
            );
        }

        distance.put(source, 0);

        pq.add(
                new Node(source, 0)
        );

        while (!pq.isEmpty()) {

            Node current =
                    pq.poll();

            String currentVertex =
                    current.vertex;

            int currentDistance =
                    current.distance;

            for (Edge edge :
                    graph.get(currentVertex)) {

                int newDistance =
                        currentDistance +
                                edge.weight;

                if (newDistance <
                        distance.get(
                                edge.destination)) {

                    distance.put(
                            edge.destination,
                            newDistance
                    );

                    pq.add(
                            new Node(
                                    edge.destination,
                                    newDistance
                            )
                    );
                }
            }
        }

        System.out.println(
                "\n===== SHORTEST PATHS ====="
        );

        for (String vertex :
                distance.keySet()) {

            System.out.println(
                    source +
                            " -> " +
                            vertex +
                            " = " +
                            distance.get(vertex)
            );
        }
    }

    static class Node
            implements Comparable<Node> {

        String vertex;
        int distance;

        Node(String vertex,
             int distance) {

            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(
                    this.distance,
                    other.distance
            );
        }
    }
}