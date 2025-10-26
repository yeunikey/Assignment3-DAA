package dev.yeunikey.algos;

import dev.yeunikey.object.AlgorithmResult;
import dev.yeunikey.object.Graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class PrimAlgorithm {

    private final Graph graph;
    private final Map<String, List<Graph.Edge>> adjList;
    private long operationsCount;

    public PrimAlgorithm(Graph graph) {
        this.graph = graph;
        this.adjList = buildAdjacencyList();
        this.operationsCount = 0;
    }

    private Map<String, List<Graph.Edge>> buildAdjacencyList() {
        Map<String, List<Graph.Edge>> adj = new HashMap<>();
        for (String vertex : graph.getVertices()) {
            adj.put(vertex, new ArrayList<>());
        }
        for (Graph.Edge edge : graph.getEdges()) {
            adj.get(edge.from).add(edge);
            adj.get(edge.to).add(new Graph.Edge(edge.to, edge.from, edge.weight));
        }
        return adj;
    }

    public AlgorithmResult findMST() {
        long startTime = System.nanoTime();
        this.operationsCount = 0;

        List<Graph.Edge> mstEdges = new ArrayList<>();
        int totalCost = 0;
        Set<String> visited = new HashSet<>();
        PriorityQueue<Graph.Edge> pq = new PriorityQueue<>();

        String startVertex = graph.getVertices().get(0);
        addVertexToMST(startVertex, visited, pq);

        while (!pq.isEmpty() && visited.size() < graph.getVertexCount()) {
            Graph.Edge minEdge = pq.poll();
            operationsCount++;

            String nextVertex;
            if (visited.contains(minEdge.from) && !visited.contains(minEdge.to)) {
                nextVertex = minEdge.to;
            } else if (visited.contains(minEdge.to) && !visited.contains(minEdge.from)) {
                nextVertex = minEdge.from;
            } else {
                continue;
            }
            operationsCount++;

            mstEdges.add(minEdge);
            totalCost += minEdge.weight;
            addVertexToMST(nextVertex, visited, pq);
        }

        long endTime = System.nanoTime();
        double executionTimeMs = (endTime - startTime) / 1_000_000.0;

        return new AlgorithmResult(mstEdges, totalCost, operationsCount, executionTimeMs);
    }

    private void addVertexToMST(String vertex, Set<String> visited, PriorityQueue<Graph.Edge> pq) {
        visited.add(vertex);
        for (Graph.Edge edge : adjList.get(vertex)) {
            operationsCount++;
            if (!visited.contains(edge.to)) {
                pq.add(edge);
                operationsCount++;
            }
        }
    }
}

