package graphs;

public class FloydWarshall {

    private static final int INF = 99999;

    private int vertices;
    private int[][] graph;

    public FloydWarshall(int vertices) {

        this.vertices = vertices;

        graph = new int[vertices][vertices];

        for (int i = 0; i < vertices; i++) {

            for (int j = 0; j < vertices; j++) {

                if (i == j) {
                    graph[i][j] = 0;
                }
                else {
                    graph[i][j] = INF;
                }
            }
        }
    }

    // Add Edge
    public void addEdge(int source,
                        int destination,
                        int weight) {

        graph[source][destination] = weight;
    }

    // Floyd Warshall Algorithm
    public void findShortestPaths() {

        int[][] distance =
                new int[vertices][vertices];

        for (int i = 0; i < vertices; i++) {

            for (int j = 0; j < vertices; j++) {

                distance[i][j] = graph[i][j];
            }
        }

        for (int k = 0; k < vertices; k++) {

            for (int i = 0; i < vertices; i++) {

                for (int j = 0; j < vertices; j++) {

                    if (distance[i][k] != INF &&
                            distance[k][j] != INF &&
                            distance[i][k] +
                                    distance[k][j]
                                    < distance[i][j]) {

                        distance[i][j] =
                                distance[i][k]
                                        + distance[k][j];
                    }
                }
            }
        }

        printSolution(distance);
    }

    private void printSolution(
            int[][] distance) {

        System.out.println(
                "\n===== FLOYD WARSHALL ====="
        );

        for (int i = 0; i < vertices; i++) {

            for (int j = 0; j < vertices; j++) {

                if (distance[i][j] == INF) {

                    System.out.print(
                            "INF "
                    );
                }
                else {

                    System.out.print(
                            distance[i][j]
                                    + " "
                    );
                }
            }

            System.out.println();
        }
    }
}