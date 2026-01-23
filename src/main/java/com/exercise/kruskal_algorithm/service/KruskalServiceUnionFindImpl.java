package com.exercise.kruskal_algorithm.service;

import com.exercise.kruskal_algorithm.model.Edge;
import com.exercise.kruskal_algorithm.model.Graph;
import com.exercise.kruskal_algorithm.model.Vertex;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KruskalServiceUnionFindImpl implements KruskalService {
    @Override
    public Graph calculateMST(Graph graph) {
        Graph minimumSpanningTree = new Graph();
        List<Vertex> vertices = graph.getAdjacencyList().keySet().stream().toList();

        UnionFind uf = new UnionFind(vertices);

        List<Edge> allEdges = graph.getAdjacencyList().keySet().stream()
                .flatMap(v -> graph.getEdgeForVertex(v).stream())
                .sorted(Comparator.comparingInt(Edge::getWeight))
                .toList();

        int edgesAdded = 0;
        int targetEdges = vertices.size() - 1;

        for (Edge edge : allEdges) {
            if (edgesAdded == targetEdges) {
                break;
            }

            if (uf.union(edge.getFrom(), edge.getTo())) {
                minimumSpanningTree.addEdge(edge.getFrom(), edge.getTo(), edge.getWeight());
                edgesAdded++;
            }
        }
        return minimumSpanningTree;
    }

    @Override
    public String implementationName() {
        return "Union Find";
    }

    public static class UnionFind {

        private final Map<Vertex, Vertex> parent = new HashMap<>();
        private final Map<Vertex, Integer> rank = new HashMap<>();

        public UnionFind(Iterable<Vertex> vertices) {
            for (Vertex v : vertices) {
                parent.put(v, v);
                rank.put(v, 0);
            }
        }

        public Vertex find(Vertex v) {
            Vertex p = parent.get(v);
            if (!p.equals(v)) {
                parent.put(v, find(p)); // path compression
            }
            return parent.get(v);
        }

        public boolean union(Vertex a, Vertex b) {
            Vertex rootA = find(a);
            Vertex rootB = find(b);

            if (rootA.equals(rootB)) {
                return false;
            }

            int rankA = rank.get(rootA);
            int rankB = rank.get(rootB);

            if (rankA < rankB) {
                parent.put(rootA, rootB);
            } else if (rankA > rankB) {
                parent.put(rootB, rootA);
            } else {
                parent.put(rootB, rootA);
                rank.put(rootA, rankA + 1);
            }

            return true;
        }
    }
}
