package data;

import java.util.*;

public class Graph {
    private final Map<String, Node> nodes = new LinkedHashMap<>();
    private final Map<String, List<String>> adj = new HashMap<>();

    public Graph() {}

    public void addNode(String id, double duration) {
        nodes.putIfAbsent(id, new Node(id, duration));
        adj.putIfAbsent(id, new ArrayList<>());
    }

    public void addEdge(String from, String to) {
        adj.computeIfAbsent(from, k -> new ArrayList<>()).add(to);
        adj.computeIfAbsent(to, k -> new ArrayList<>());
    }

    public Map<String, List<String>> getAdj() {
        return adj;
    }

    public Map<String, List<String>> getAdjList() {
        return adj;
    }

    public int getEdgeCount() {
        int count = 0;
        for (List<String> list : adj.values()) {
            count += list.size();
        }
        return count;
    }

    public Set<String> getNodes() {
        return nodes.keySet();
    }

    public static class Node {
        public final String id;
        public final double duration;

        public Node(String id, double duration) {
            this.id = id;
            this.duration = duration;
        }
    }

    @Override
    public String toString() {
        return adj.toString();
    }
}
