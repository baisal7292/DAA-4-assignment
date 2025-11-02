package metrics;

public interface Metrics {
    void add(String key, int value);

    void startTimer();
    void stopTimer();
    long elapsedNanos();
    void inc(String counter);
    long get(String counter);

    void increment(String dfsCalls);
}
