package metrics;

import java.util.HashMap;
import java.util.Map;

public class SimpleMetrics implements Metrics {
    private final Map<String, Integer> metrics = new HashMap<>();

    @Override
    public void increment(String key) {
        metrics.put(key, metrics.getOrDefault(key, 0) + 1);
    }

    @Override
    public void add(String key, int value) {
        metrics.put(key, metrics.getOrDefault(key, 0) + value);
    }

    @Override
    public void startTimer() {

    }

    @Override
    public void stopTimer() {

    }

    @Override
    public long elapsedNanos() {
        return 0;
    }

    @Override
    public void inc(String counter) {

    }

    public long get(String key) {
        return metrics.getOrDefault(key, 0);
    }

    public Map<String, Integer> getAll() {
        return metrics;
    }

    @Override
    public String toString() {
        return metrics.toString();
    }
}
