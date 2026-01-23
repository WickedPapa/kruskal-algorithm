package com.exercise.kruskal_algorithm.service;

import com.exercise.kruskal_algorithm.model.Graph;
import com.exercise.kruskal_algorithm.model.Vertex;

public interface KruskalService {
    Graph calculateMST(Graph graph);
    String implementationName();
    default Graph printInfoCalculateMST(Graph graph) {
        System.out.println("------------------------------------------------------------------------");
        System.out.println("WELCOME TO KRUSKAL'S ALGORITHM IMPLEMENTATION");
        System.out.println("Using implementation: " + implementationName());
        System.out.println("You can change the implementation in the application.yaml");
        System.out.println("------------------------------------------------------------------------");
        System.out.println("GRAPH:");
        System.out.println(graph);
        long start = System.nanoTime();
        Graph minimumSpanningTree = calculateMST(graph);
        long end = System.nanoTime();
        long durationNs = end - start;
        System.out.println("MINIMUM SPANNING TREE:");
        System.out.println(minimumSpanningTree);
        System.out.println("Execution time: " + durationNs + " ns (" + (durationNs / 1_000_000.0) + " ms)");
        return minimumSpanningTree;
    }
}
