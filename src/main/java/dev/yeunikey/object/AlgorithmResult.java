package dev.yeunikey.object;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.List;


public class AlgorithmResult {

    private final List<Graph.Edge> mstEdges;
    private final int totalCost;
    private long operationsCount;
    private final double executionTimeMs;

    public AlgorithmResult(List<Graph.Edge> mstEdges, int totalCost, long operationsCount, double executionTimeMs) {
        this.mstEdges = mstEdges;
        this.totalCost = totalCost;
        this.operationsCount = operationsCount;
        this.executionTimeMs = executionTimeMs;
    }

    public List<Graph.Edge> getMstEdges() {
        return mstEdges;
    }

    public int getTotalCost() {
        return totalCost;
    }

    public long getOperationsCount() {
        return operationsCount;
    }

    public double getExecutionTimeMs() {
        return executionTimeMs;
    }

    public void incrementOperations() {
        this.operationsCount++;
    }

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("total_cost", totalCost);
        json.put("operations_count", operationsCount);

        double roundedTime = Math.round(executionTimeMs * 100.0) / 100.0;
        json.put("execution_time_ms", roundedTime);

        JSONArray edgesArray = new JSONArray();
        for (Graph.Edge edge : mstEdges) {
            JSONObject edgeJson = new JSONObject();
            edgeJson.put("from", edge.from);
            edgeJson.put("to", edge.to);
            edgeJson.put("weight", edge.weight);
            edgesArray.put(edgeJson);
        }
        json.put("mst_edges", edgesArray);

        return json;
    }
}

