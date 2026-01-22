package com.exercise.kruskal_algorithm.service;

import com.exercise.kruskal_algorithm.model.Graph;
import com.exercise.kruskal_algorithm.model.Vertex;

public interface KruskalService {
    Graph calculateMST(Graph graph, Vertex first);
    String implementationName();
    default Graph printInfoCalculateMST(Graph graph, Vertex first) {
        System.out.println("------------------------------------------------------------------------");
        System.out.println("WELCOME TO KRUSKAL'S ALGORITHM IMPLEMENTATION");
        System.out.println("Using implementation: " + implementationName());
        System.out.println("You can change the implementation in configuration/BeanConfig.java");
        System.out.println("------------------------------------------------------------------------");
        return calculateMST(graph, first);
    }
}
