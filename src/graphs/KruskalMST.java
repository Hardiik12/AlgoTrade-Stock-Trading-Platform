package graphs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KruskalMST {

    static class Edge implements Comparable<Edge> {

        int source;
        int destination;
        int weight;

        Edge(int source,
             int destination,
             int weight) {

            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge other) {
            return Integer.compare(
                    this.weight,
                    other.weight
            );
        }
    }

    static class DisjointSet {

        int[] parent;
        int[] rank;

        DisjointSet(int n) {

            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {

            if (parent[x] != x) {

                parent[x] =
                        find(parent[x]);
            }

            return parent[x];
        }

        void union(int x, int y) {

            int rootX = find(x);
            int rootY = find(y);

            if (rootX == rootY)
                return;

            if (rank[rootX] <
                    rank[rootY]) {

                parent[rootX] =
                        rootY;
            }
            else if (rank[rootX] >
                    rank[rootY]) {

                parent[rootY] =
                        rootX;
            }
            else {

                parent[rootY] =
                        rootX;

                rank[rootX]++;
            }
        }
    }

    private int vertices;

    private List<Edge> edges;

    public KruskalMST(int vertices) {

        this.vertices = vertices;

        edges = new ArrayList<>();
    }

    public void addEdge(int source,
                        int destination,
                        int weight) {

        edges.add(
                new Edge(
                        source,
                        destination,
                        weight
                )
        );
    }

    public void findMST() {

        Collections.sort(edges);

        DisjointSet ds =
                new DisjointSet(vertices);

        List<Edge> mst =
                new ArrayList<>();

        int totalCost = 0;

        for (Edge edge : edges) {

            int rootSource =
                    ds.find(edge.source);

            int rootDestination =
                    ds.find(edge.destination);

            if (rootSource !=
                    rootDestination) {

                mst.add(edge);

                totalCost +=
                        edge.weight;

                ds.union(
                        rootSource,
                        rootDestination
                );
            }
        }

        System.out.println(
                "\n===== KRUSKAL MST ====="
        );

        for (Edge edge : mst) {

            System.out.println(
                    edge.source +
                            " - " +
                            edge.destination +
                            " : " +
                            edge.weight
            );
        }

        System.out.println(
                "Total Cost = "
                        + totalCost
        );
    }
}