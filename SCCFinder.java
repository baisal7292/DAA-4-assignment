package data;

import java.util.*;

public class SCCFinder {
    private static Map<String, List<String>> graph;
    private static Map<String, Integer> index, lowlink;
    private static Stack<String> stack;
    private static Set<String> onStack;
    private static int time;
    private static List<List<String>> components;

    public static List<List<String>> findSCC(Graph g) {
        graph = g.getAdjList();
        index = new HashMap<>();
        lowlink = new HashMap<>();
        stack = new Stack<>();
        onStack = new HashSet<>();
        components = new ArrayList<>();
        time = 0;

        for (String v : graph.keySet()) {
            if (!index.containsKey(v)) {
                dfs(v);
            }
        }

        return components;
    }

    private static void dfs(String v) {
        index.put(v, time);
        lowlink.put(v, time);
        time++;
        stack.push(v);
        onStack.add(v);

        for (String w : graph.get(v)) {
            if (!index.containsKey(w)) {
                dfs(w);
                lowlink.put(v, Math.min(lowlink.get(v), lowlink.get(w)));
            } else if (onStack.contains(w)) {
                lowlink.put(v, Math.min(lowlink.get(v), index.get(w)));
            }
        }

        if (lowlink.get(v).equals(index.get(v))) {
            List<String> comp = new ArrayList<>();
            String node;
            do {
                node = stack.pop();
                onStack.remove(node);
                comp.add(node);
            } while (!node.equals(v));
            components.add(comp);
        }
    }
}
