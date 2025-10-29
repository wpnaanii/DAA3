package org.example;

import java.util.*;

public class PrimAlgorithm {
    public static Map<String, Object> findMST(Graph graph) {
        long start = System.nanoTime();
        int operations = 0;

        Map<String, List<Edge>> adj = graph.getAdjacencyList();
        Set<String> visited = new HashSet<>();
        List<Edge> mstEdges = new ArrayList<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>();

        String startNode = graph.nodes.get(0);
        visited.add(startNode);
        pq.addAll(adj.get(startNode));

        while (!pq.isEmpty() && mstEdges.size() < graph.nodes.size() - 1) {
            Edge edge = pq.poll();
            operations++;

            if (visited.contains(edge.to)) continue;

            mstEdges.add(edge);
            visited.add(edge.to);

            for (Edge next : adj.get(edge.to)) {
                if (!visited.contains(next.to)) pq.add(next);
                operations++;
            }
        }

        int totalCost = mstEdges.stream().mapToInt(e -> e.weight).sum();
        long end = System.nanoTime();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("mst_edges", mstEdges);
        result.put("total_cost", totalCost);
        result.put("operations_count", operations);
        result.put("execution_time_ms", (end - start) / 1_000_000.0);
        return result;
    }
}
