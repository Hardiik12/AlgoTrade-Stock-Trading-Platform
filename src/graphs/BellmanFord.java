package graphs;

import java.util.ArrayList;
import java.util.List;

public class BellmanFord {

    static class Edge {

        String source;
        String destination;
        int weight;

        Edge(String source,
             String destination,
             int weight) {

            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    private List<Edge> edges;
    private List<String> vertices;

    public BellmanFord() {

        edges = new ArrayList<>();
        vertices = new ArrayList<>();
    }

    public void addVertex(String vertex) {

        if (!vertices.contains(vertex)) {
            vertices.add(vertex);
        }
    }

    public void addEdge(String source,
                        String destination,
                        int weight) {

        addVertex(source);
        addVertex(destination);

        edges.add(
                new Edge(
                        source,
                        destination,
                        weight
                )
        );
    }

    public void shortestPath(String source) {

        int V = vertices.size();

        int[] distance =
                new int[V];

        for (int i = 0; i < V; i++) {

            distance[i] =
                    Integer.MAX_VALUE;
        }

        int sourceIndex =
                vertices.indexOf(source);

        distance[sourceIndex] = 0;

        // Relax edges V-1 times

        for (int i = 1; i < V; i++) {

            for (Edge edge : edges) {

                int u =
                        vertices.indexOf(
                                edge.source
                        );

                int v =
                        vertices.indexOf(
                                edge.destination
                        );

                if (distance[u] !=
                        Integer.MAX_VALUE &&
                        distance[u] +
                                edge.weight <
                                distance[v]) {

                    distance[v] =
                            distance[u]
                                    + edge.weight;
                }
            }
        }

        // Check Negative Cycle

        boolean negativeCycle =
                false;

        for (Edge edge : edges) {

            int u =
                    vertices.indexOf(
                            edge.source
                    );

            int v =
                    vertices.indexOf(
                            edge.destination
                    );

            if (distance[u] !=
                    Integer.MAX_VALUE &&
                    distance[u] +
                            edge.weight <
                            distance[v]) {

                negativeCycle = true;
                break;
            }
        }

        if (negativeCycle) {

            System.out.println(
                    "\nNegative Cycle Detected!"
            );

            return;
        }

        System.out.println(
                "\n===== BELLMAN FORD ====="
        );

        for (int i = 0;
             i < V;
             i++) {

            System.out.println(
                    source +
                            " -> " +
                            vertices.get(i)
                            + " = " +
                            distance[i]
            );
        }
    }
}