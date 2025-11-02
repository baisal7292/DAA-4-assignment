package data;

import java.util.*;

public class LongestPathFinder {
    public static List<String> findLongestPath(Graph g) {
        Map<String, List<String>> adj = g.getAdjList();
        List<String> topo = topologicalSort(adj);
        Map<String, Double> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();

        for (String v : adj.keySet()) {
            dist.put(v, 0.0);
        }

        for (String u : topo) {
            for (String v : adj.get(u)) {
                double w = 1.0;
                if (dist.get(v) < dist.get(u) + w) {
                    dist.put(v, dist.get(u) + w);
                    parent.put(v, u);
                }
            }
        }

        String end = Collections.max(dist.entrySet(), Map.Entry.comparingByValue()).getKey();
        List<String> path = new ArrayList<>();
        while (end != null) {
            path.add(end);
            end = parent.get(end);
        }
        Collections.reverse(path);
        return path;
    }

    private static List<String> topologicalSort(Map<String, List<String>> adj) {
        Map<String, Integer> indeg = new HashMap<>();
        for (String v : adj.keySet()) indeg.putIfAbsent(v, 0);
        for (List<String> edges : adj.values())
            for (String w : edges)
                indeg.put(w, indeg.getOrDefault(w, 0) + 1);

        Queue<String> q = new LinkedList<>();
        for (String v : indeg.keySet())
            if (indeg.get(v) == 0)
                q.add(v);

        List<String> order = new ArrayList<>();
        while (!q.isEmpty()) {
            String v = q.poll();
            order.add(v);
            for (String w : adj.getOrDefault(v, List.of())) {
                indeg.put(w, indeg.get(w) - 1);
                if (indeg.get(w) == 0)
                    q.add(w);
            }
        }
        return order;
    }
}
