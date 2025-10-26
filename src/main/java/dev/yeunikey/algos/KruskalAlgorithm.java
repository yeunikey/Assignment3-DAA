package dev.yeunikey.algos;

import dev.yeunikey.object.AlgorithmResult;
import dev.yeunikey.object.Graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KruskalAlgorithm {

    private final Graph graph;
    private long operationsCount;

    public KruskalAlgorithm(Graph graph) {
        this.graph = graph;
        this.operationsCount = 0;
    }

    public AlgorithmResult findMST() {
        long startTime = System.nanoTime();
        this.operationsCount = 0;

        List<Graph.Edge> mstEdges = new ArrayList<>();
        int totalCost = 0;

        List<Graph.Edge> sortedEdges = new ArrayList<>(graph.getEdges());
        Collections.sort(sortedEdges);
        int E = sortedEdges.size();
        if (E > 0) {
            this.operationsCount += (long) (E * Math.log(E) / Math.log(2));
        }

        DisjointSet ds = new DisjointSet(graph.getVertices());

        for (Graph.Edge edge : sortedEdges) {
            String rootFrom = ds.find(edge.from);
            String rootTo = ds.find(edge.to);

            if (!rootFrom.equals(rootTo)) {
                mstEdges.add(edge);
                totalCost += edge.weight;

                ds.union(rootFrom, rootTo);
            }
        }

        long endTime = System.nanoTime();
        double executionTimeMs = (endTime - startTime) / 1_000_000.0;

        return new AlgorithmResult(mstEdges, totalCost, operationsCount, executionTimeMs);
    }

    private class DisjointSet {
        private final Map<String, String> parent = new HashMap<>();

        public DisjointSet(List<String> vertices) {
            for (String vertex : vertices) {
                parent.put(vertex, vertex);
            }
        }

        public String find(String vertex) {
            operationsCount++;
            if (parent.get(vertex).equals(vertex)) {
                return vertex;
            }
            String root = find(parent.get(vertex));
            parent.put(vertex, root);
            return root;
        }

        public void union(String vertex1, String vertex2) {
            operationsCount++;
            String root1 = find(vertex1);
            String root2 = find(vertex2);
            if (!root1.equals(root2)) {
                parent.put(root1, root2);
            }
        }
    }
}

