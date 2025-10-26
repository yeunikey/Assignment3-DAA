package dev.yeunikey;

import dev.yeunikey.algos.KruskalAlgorithm;
import dev.yeunikey.algos.PrimAlgorithm;
import dev.yeunikey.object.AlgorithmResult;
import dev.yeunikey.object.Graph;
import dev.yeunikey.utils.JsonFileHandler;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: java -jar <jar-file-name> <input-file.json> <output-file.json>");
            System.err.println("Порядок использования: java -jar <имя-jar-файла> <входной-файл.json> <выходной-файл.json>");
            return;
        }
        String inputFile = args[0];
        String outputFile = args[1];

        System.out.println("Starting MST optimization...");
        System.out.println("Input file (Входной файл): " + inputFile);
        System.out.println("Output file (Выходной файл): " + outputFile);

        try {
            JSONArray graphsArray = JsonFileHandler.readGraphs(inputFile);

            JSONArray resultsArray = new JSONArray();

            for (int i = 0; i < graphsArray.length(); i++) {
                JSONObject graphJson = graphsArray.getJSONObject(i);
                int graphId = graphJson.getInt("id");
                System.out.println("Processing Graph ID: " + graphId);

                List<String> nodes = new ArrayList<>();
                graphJson.getJSONArray("nodes").forEach(node -> nodes.add((String) node));

                List<Graph.Edge> edges = new ArrayList<>();
                JSONArray edgesArray = graphJson.getJSONArray("edges");
                for (int j = 0; j < edgesArray.length(); j++) {
                    JSONObject edgeJson = edgesArray.getJSONObject(j);
                    edges.add(new Graph.Edge(
                            edgeJson.getString("from"),
                            edgeJson.getString("to"),
                            edgeJson.getInt("weight")
                    ));
                }

                Graph graph = new Graph(nodes, edges);

                PrimAlgorithm prim = new PrimAlgorithm(graph);
                AlgorithmResult primResult = prim.findMST();

                KruskalAlgorithm kruskal = new KruskalAlgorithm(graph);
                AlgorithmResult kruskalResult = kruskal.findMST();

                JSONObject graphResult = new JSONObject();
                graphResult.put("graph_id", graphId);

                JSONObject inputStats = new JSONObject();
                inputStats.put("vertices", graph.getVertexCount());
                inputStats.put("edges", graph.getEdgeCount());
                graphResult.put("input_stats", inputStats);

                graphResult.put("prim", primResult.toJson());
                graphResult.put("kruskal", kruskalResult.toJson());

                resultsArray.put(graphResult);
            }

            JSONObject outputData = new JSONObject();
            outputData.put("results", resultsArray);

            JsonFileHandler.writeResults(outputFile, outputData);
            System.out.println("Successfully wrote results to " + outputFile);

        } catch (IOException e) {
            System.err.println("Error reading or writing file: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}


