package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String inputPath = "input.json";
        String outputPath = "output.json";

        List<Graph> graphs = JsonUtils.readGraphs(inputPath);
        List<Map<String, Object>> results = new ArrayList<>();

        int id = 1;
        for (Graph g : graphs) {
            Map<String, Object> graphResult = new LinkedHashMap<>();
            graphResult.put("graph_id", id++);
            Map<String, Object> inputStats = Map.of(
                    "vertices", g.nodes.size(),
                    "edges", g.edges.size()
            );
            graphResult.put("input_stats", inputStats);
            graphResult.put("prim", PrimAlgorithm.findMST(g));
            graphResult.put("kruskal", KruskalAlgorithm.findMST(g));
            results.add(graphResult);
        }

        JsonUtils.writeResults(outputPath, results);
        System.out.println("✅ Results saved to " + outputPath);
    }
}
