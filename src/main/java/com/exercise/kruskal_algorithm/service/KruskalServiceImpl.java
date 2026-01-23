package com.exercise.kruskal_algorithm.service;

import com.exercise.kruskal_algorithm.model.Edge;
import com.exercise.kruskal_algorithm.model.Graph;
import com.exercise.kruskal_algorithm.model.Vertex;

import java.util.*;
import java.util.stream.Collectors;

public class KruskalServiceImpl implements KruskalService {

    @Override
    public Graph calculateMST(Graph graph) {
        Graph minimumSpanningTree = new Graph();
        List<Vertex> vertices = graph.getAdjacencyList().keySet().stream().toList();
        List<Edge> allEdges = new ArrayList<>(graph.getAdjacencyList().values().stream()
            .flatMap(Set::stream)
            .collect(Collectors.toMap(
                    e -> {
                        String a = e.getFrom().getId();
                        String b = e.getTo().getId();
                        return a.compareTo(b) < 0
                                ? a + "-" + b + "-" + e.getWeight()
                                : b + "-" + a + "-" + e.getWeight();
                    },
                    e -> e,
                    (e1, e2) -> e1
            ))
            .values().stream()
            .sorted(Comparator.comparing(Edge::getWeight))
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
