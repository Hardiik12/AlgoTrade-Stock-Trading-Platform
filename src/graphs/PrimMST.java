package graphs;

import java.util.*;

public class PrimMST {

    static class Edge {

        int destination;
        int weight;

        Edge(int destination,
             int weight) {

            this.destination = destination;
            this.weight = weight;
        }
    }

    static class Node
            implements Comparable<Node> {

        int vertex;
        int weight;

        Node(int vertex,
             int weight) {

            this.vertex = vertex;
            this.weight = weight;
        }

        @Override
        public int compareTo(Node other) {

            return Integer.compare(
                    this.weight,
                    other.weight
            );
        }
    }

    private int vertices;

    private List<List<Edge>> graph;

    public PrimMST(int vertices) {

        this.vertices = vertices;

        graph = new ArrayList<>();

        for (int i = 0;
             i < vertices;
             i++) {

            graph.add(
                    new ArrayList<>()
            );
        }
    }

    public void addEdge(int source,
                        int destination,
                        int weight) {

        graph.get(source)
                .add(
                        new Edge(
                                destination,
                                weight
                        )
                );

        graph.get(destination)
                .add(
                        new Edge(
                                source,
                                weight
                        )
                );
    }

    public void findMST() {

        boolean[] visited =
                new boolean[vertices];

        PriorityQueue<Node> pq =
                new PriorityQueue<>();

        pq.add(new Node(0, 0));

        int totalCost = 0;

        System.out.println(
                "\n===== PRIM MST ====="
        );

        while (!pq.isEmpty()) {

            Node current =
                    pq.poll();

            int u =
                    current.vertex;

            if (visited[u]) {
                continue;
            }

            visited[u] = true;

            totalCost +=
                    current.weight;

            System.out.println(
                    "Vertex: "
                            + u
                            + " Weight: "
                            + current.weight
            );

            for (Edge edge :
                    graph.get(u)) {

                if (!visited[
                        edge.destination]) {

                    pq.add(
                            new Node(
                                    edge.destination,
                                    edge.weight
                            )
                    );
                }
            }
        }

        System.out.println(
                "Total Cost = "
                        + totalCost
        );
    }
}