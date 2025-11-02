package graph.dagsp;

import graph.scc.CondensationBuilder.Condensation;
import metrics.SimpleMetrics;

import java.util.*;

public class DagSP {
    private final Condensation g;
    private final Map<Integer, Double> weight;
    private final SimpleMetrics metrics;

    public DagSP(Condensation g, Map<Integer, Double> weight, SimpleMetrics metrics) {
        this.g = g;
        this.weight = weight;
        this.metrics = metrics;
    }


    public PathResult longestPath(int i, List<Integer> topoOrder) {
        Map<Integer, Double> dist = new HashMap<>();
        Map<Integer, Integer> prev = new HashMap<>();


        for (Integer v : g.adj.keySet()) {
            dist.put(v, weight.getOrDefault(v, 0.0));
            prev.put(v, -1);
        }


        for (Integer u : topoOrder) {
            for (Integer v : g.adj.getOrDefault(u, Collections.emptyList())) {
                metrics.inc("relaxations");
                double alt = dist.get(u) + weight.getOrDefault(v, 0.0);
                if (alt > dist.get(v)) {
                    dist.put(v, alt);
                    prev.put(v, u);
                }
            }
        }


        Integer sink = null;
        double maxLen = Double.NEGATIVE_INFINITY;
        for (var e : dist.entrySet()) {
            if (e.getValue() > maxLen) {
                maxLen = e.getValue();
                sink = e.getKey();
            }
        }

        return new PathResult(dist, prev, sink);
    }


    public static class PathResult {
        private final Map<Integer, Double> dist;
        private final Map<Integer, Integer> prev;
        private final Integer sink;

        public PathResult(Map<Integer, Double> dist, Map<Integer, Integer> prev, Integer sink) {
            this.dist = dist;
            this.prev = prev;
            this.sink = sink;
        }

        public double length() {
            return dist.getOrDefault(sink, 0.0);
        }

        public Integer sink() {
            return sink;
        }


        public List<Integer> reconstruct(int start, int end) {
            List<Integer> path = new ArrayList<>();
            int cur = end;
            while (cur != start && cur != -1) {
                path.add(cur);
                cur = prev.getOrDefault(cur, -1);
            }
            path.add(start);
            Collections.reverse(path);
            return path;
        }
    }
}
