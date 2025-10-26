package dev.yeunikey.utils;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonFileHandler {

    public static JSONArray readGraphs(String filePath) throws IOException {
        String jsonContent = new String(Files.readAllBytes(Paths.get(filePath)));
        JSONObject inputData = new JSONObject(jsonContent);
        return inputData.getJSONArray("graphs");
    }

    public static void writeResults(String filePath, JSONObject outputData) throws IOException {
        try (FileWriter file = new FileWriter(filePath)) {
            file.write(outputData.toString(4));
        }
    }

}

