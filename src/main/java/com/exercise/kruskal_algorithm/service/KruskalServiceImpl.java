package com.exercise.kruskal_algorithm.service;

import com.exercise.kruskal_algorithm.model.Edge;
import com.exercise.kruskal_algorithm.model.Graph;
import com.exercise.kruskal_algorithm.model.Vertex;

import java.util.*;

public class KruskalServiceImpl implements KruskalService {

    @Override
    public Graph calculateMST(Graph graph) {
        Graph minimumSpanningTree = new Graph();
        List<Vertex> vertices = graph.getAdjacencyList().keySet().stream().toList();
        List<Edge> allEdges = new ArrayList<>(graph.getAdjacencyList().keySet().stream()
                .flatMap(v -> graph.getEdgeForVertex(v).stream())
                .sorted(Comparator.comparingInt(Edge::getWeight))
                .toList());
        Map<Vertex, Integer> groupsMap = new HashMap<>();
        for (int i = 0; i < vertices.size(); i++) {
            groupsMap.put(vertices.get(i), i);
        }
        int edgesAdded = 0;
        while (edgesAdded < vertices.size() - 1 && !allEdges.isEmpty()) {
            Edge edge = allEdges.getFirst();
            int groupFrom = groupsMap.get(edge.getFrom());
            int groupTo = groupsMap.get(edge.getTo());
            if(groupFrom != groupTo) {
                groupsMap.entrySet().stream()
                    .filter(entry -> Objects.equals(entry.getValue(), groupTo))
                    .forEach(entry -> entry.setValue(groupFrom));
                minimumSpanningTree.addEdge(edge.getFrom(), edge.getTo(), edge.getWeight());
                edgesAdded++;
            }
            allEdges.removeFirst();
        }
        return minimumSpanningTree;
    }

    @Override
    public String implementationName() {
        return "Simple Implementation";
    }
}
