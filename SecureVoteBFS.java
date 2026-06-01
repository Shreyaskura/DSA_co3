import java.util.*;

class Graph {
    private int vertices;
    private LinkedList<Integer>[] adjList;

    Graph(int vertices) {
        this.vertices = vertices;
        adjList = new LinkedList[vertices];

        for (int i = 0; i < vertices; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    // Connect voter nodes and polling stations
    void addEdge(int source, int destination) {
        adjList[source].add(destination);
        adjList[destination].add(source); // Undirected graph
    }

    // BFS Traversal
    void BFS(int startNode) {
        boolean[] visited = new boolean[vertices];

        Queue<Integer> queue = new LinkedList<>();

        visited[startNode] = true;
        queue.add(startNode);

        System.out.println("Election Monitoring using BFS:");

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print("Node " + current + " -> ");

            for (int neighbor : adjList[current]) {

                // Fraud Detection
                if (visited[neighbor]) {
                    System.out.print("[Repeated Connection: " + neighbor + "] ");
                }

                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
            System.out.println();
        }
    }

    // Vote Count Analytics
    void voteCount() {
        Random random = new Random();

        System.out.println("\nVote Count Analytics:");
        for (int i = 0; i < vertices; i++) {
            int votes = random.nextInt(100) + 1;
            System.out.println("Polling Station " + i + " : " + votes + " votes");
        }
    }
}

public class SecureVoteBFS {
    public static void main(String[] args) {

        // Create graph with voter nodes/polling stations
        Graph electionGraph = new Graph(7);

        electionGraph.addEdge(0, 1);
        electionGraph.addEdge(0, 2);
        electionGraph.addEdge(1, 3);
        electionGraph.addEdge(1, 4);
        electionGraph.addEdge(2, 5);
        electionGraph.addEdge(2, 6);

        System.out.println("=== SecureVote Election Monitoring System ===\n");

        // BFS Traversal
        electionGraph.BFS(0);

        // Election Analytics
        electionGraph.voteCount();

        System.out.println("\nElection Auditing Completed Successfully.");
    }
}
