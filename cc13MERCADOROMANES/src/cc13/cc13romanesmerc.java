package cc13;

import java.util.*;

public class cc13romanesmerc {

	// crjz benedict mercado romanes & euan jorn dy mercado
	
    static final int V = 11; // total number of vertices in the graph

    // this method finds the vertex with the smallest distance value
    static int minDistance(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE, minIndex = -1;
        for (int v = 0; v < V; v++) {
            if (!visited[v] && dist[v] <= min) {
                min = dist[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    // this is the main implementation of dijkstra's algorithm
    static void dijkstra(int[][] graph, int src) {
        int[] dist = new int[V]; // stores shortest distance from source to each vertex
        boolean[] visited = new boolean[V]; // keeps track of vertices that are already visited

        // initialize all distances as infinite and mark all vertices as unvisited
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(visited, false);
        dist[src] = 0; // distance from source to itself is always 0

        // loop through all vertices to find the shortest paths
        for (int count = 0; count < V - 1; count++) {
            int u = minDistance(dist, visited); // pick the vertex with the smallest distance
            if (u == -1) break; // if there are no more reachable vertices, stop
            visited[u] = true; // mark the chosen vertex as visited

            // update the distances of all adjacent vertices of the chosen vertex
            for (int v = 0; v < V; v++) {
                // update dist[v] if it’s not visited, there’s an edge, and new path is shorter
                if (!visited[v] && graph[u][v] != 0 &&
                    dist[u] != Integer.MAX_VALUE &&
                    dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        // display the final result
        System.out.println("Dijkstra's Algorithm Implementation");
        System.out.println("Source Vertex: " + src);
        System.out.println("Number of Vertices: " + V);
        for (int i = 0; i < V; i++) {
            System.out.println("to vertex " + i + " distance: " + dist[i]);
        }
    }

    public static void main(String[] args) {
        // data structure used: adjacency matrix
        // this 2d array represents the weighted graph
        // graph[u][v] means there’s an edge from vertex u to v with a certain weight
        // if graph[u][v] = 0, it means no direct edge between u and v
        int[][] graph = {
            {0,1,0,0,0,3,0,0,0,2,0},
            {1,0,4,0,0,0,0,0,0,0,0},
            {0,4,0,2,0,0,0,0,0,0,0},
            {0,0,2,0,0,0,0,0,0,0,0},
            {0,0,0,0,0,2,0,0,0,0,0},
            {3,0,0,0,2,0,4,4,0,0,0},
            {0,0,0,0,0,4,0,1,0,0,0},
            {0,0,0,0,0,4,1,0,0,0,0},
            {0,0,0,0,0,0,0,0,0,5,0},
            {2,0,0,0,0,0,0,0,5,0,4},
            {0,0,0,0,0,0,0,0,0,4,0}
        };

        int source = 0; // starting vertex
        dijkstra(graph, source); // run dijkstra’s algorithm
    }
}


