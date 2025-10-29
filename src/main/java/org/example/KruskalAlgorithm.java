package org.example;

import java.util.*;

public class KruskalAlgorithm {
    static class UnionFind {
        Map<String, String> parent = new HashMap<>();

        String find(String x) {
            if (!parent.get(x).equals(x))
                parent.put(x, find(parent.get(x)));
            return parent.get(x);
        }

        void union(String a, String b) {
            String rootA = find(a);
            String rootB = find(b);
            if (!rootA.equals(rootB)) parent.put(rootA, rootB);
        }

        void makeSet(List<String> nodes) {
            for (String n : nodes) parent.put(n, n);
        }
    }

    public static Map<String, Object> findMST(Graph graph) {
        long start = System.nanoTime();
        int operations = 0;

        List<Edge> sortedEdges = new ArrayList<>(graph.edges);
        Collections.sort(sortedEdges);

        UnionFind uf = new UnionFind();
        uf.makeSet(graph.nodes);

        List<Edge> mstEdges = new ArrayList<>();
        for (Edge e : sortedEdges) {
            operations++;
            String rootA = uf.find(e.from);
            String rootB = uf.find(e.to);

            if (!rootA.equals(rootB)) {
                mstEdges.add(e);
                uf.union(e.from, e.to);
            }

            if (mstEdges.size() == graph.nodes.size() - 1) break;
        }

        int totalCost = mstEdges.stream().mapToInt(x -> x.weight).sum();
        long end = System.nanoTime();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("mst_edges", mstEdges);
        result.put("total_cost", totalCost);
        result.put("operations_count", operations);
        result.put("execution_time_ms", (end - start) / 1_000_000.0);
        return result;
    }
}
