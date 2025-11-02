package graph.scc;

import data.Graph;
import metrics.SimpleMetrics;

import java.util.*;

/**
 * Алгоритм Тарьяна для поиска сильно связанных компонент (SCC).
 * Работает с Graph и метриками.
 */
public class TarjanSCC {
    private final Graph g;
    private final SimpleMetrics metrics;

    private final Map<String, Integer> index = new HashMap<>();
    private final Map<String, Integer> lowlink = new HashMap<>();
    private final Deque<String> stack = new ArrayDeque<>();
    private final Set<String> onStack = new HashSet<>();
    private final List<List<String>> sccList = new ArrayList<>();

    private int time = 0;

    public TarjanSCC(Graph g, SimpleMetrics metrics) {
        this.g = g;
        this.metrics = metrics;
    }

    /** Запуск алгоритма Тарьяна */
    public List<List<String>> run() {
        for (String v : g.getAdj().keySet()) {
            if (!index.containsKey(v)) {
                dfs(v);
            }
        }
        return sccList;
    }

    /** Рекурсивный поиск в глубину */
    private void dfs(String v) {
        index.put(v, time);
        lowlink.put(v, time);
        time++;
        stack.push(v);
        onStack.add(v);

        metrics.increment("dfs_calls");

        for (String w : g.getAdj().getOrDefault(v, Collections.emptyList())) {
            if (!index.containsKey(w)) {
                dfs(w);
                lowlink.put(v, Math.min(lowlink.get(v), lowlink.get(w)));
            } else if (onStack.contains(w)) {
                lowlink.put(v, Math.min(lowlink.get(v), index.get(w)));
            }
        }

        if (lowlink.get(v).equals(index.get(v))) {
            List<String> component = new ArrayList<>();
            String w;
            do {
                w = stack.pop();
                onStack.remove(w);
                component.add(w);
            } while (!w.equals(v));
            sccList.add(component);
        }
    }
}
