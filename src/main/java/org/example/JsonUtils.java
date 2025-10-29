package org.example;

import com.google.gson.*;
import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

public class JsonUtils {

    static class EdgeAdapter implements JsonSerializer<Edge> {
        public JsonElement serialize(Edge e, Type t, JsonSerializationContext ctx) {
            JsonObject obj = new JsonObject();
            obj.addProperty("from", e.from);
            obj.addProperty("to", e.to);
            obj.addProperty("weight", e.weight);
            return obj;
        }
    }

    public static List<Graph> readGraphs(String path) throws IOException {
        Gson gson = new Gson();
        Reader reader = new FileReader(path);
        JsonObject json = gson.fromJson(reader, JsonObject.class);
        reader.close();

        List<Graph> graphs = new ArrayList<>();
        for (JsonElement g : json.getAsJsonArray("graphs")) {
            JsonObject obj = g.getAsJsonObject();
            int id = obj.get("id").getAsInt();

            List<String> nodes = new ArrayList<>();
            for (JsonElement n : obj.getAsJsonArray("nodes"))
                nodes.add(n.getAsString());

            List<Edge> edges = new ArrayList<>();
            for (JsonElement e : obj.getAsJsonArray("edges")) {
                JsonObject edge = e.getAsJsonObject();
                edges.add(new Edge(edge.get("from").getAsString(),
                        edge.get("to").getAsString(),
                        edge.get("weight").getAsInt()));
            }

            graphs.add(new Graph(nodes, edges));
        }
        return graphs;
    }

    public static void writeResults(String path, List<Map<String, Object>> results) throws IOException {
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(Edge.class, new EdgeAdapter())
                .create();
        Map<String, Object> output = new HashMap<>();
        output.put("results", results);
        FileWriter writer = new FileWriter(path);
        gson.toJson(output, writer);
        writer.close();
    }
}
