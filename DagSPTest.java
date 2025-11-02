package graph.tests;

import graph.dagsp.DagSP;
import graph.scc.CondensationBuilder;
import metrics.SimpleMetrics;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class DagSPTest {

    @Test
    public void testLongestPath() {
        CondensationBuilder.Condensation c = new CondensationBuilder.Condensation();
        c.adj.put(0, List.of(1, 2));
        c.adj.put(1, List.of(3));
        c.adj.put(2, List.of(3));
        c.adj.put(3, new ArrayList<>());

        Map<Integer, Double> dur = Map.of(
                0, 2.0,
                1, 3.0,
                2, 1.0,
                3, 5.0
        );

        List<Integer> topo = List.of(0, 1, 2, 3);
        DagSP dagsp = new DagSP(c, dur, new SimpleMetrics());

        var res = dagsp.longestPath(0, topo);

        assertEquals(10.0, res.length(), 0.01);
    }

    @Test
    public void testShortestPathFromSource() {
        CondensationBuilder.Condensation c = new CondensationBuilder.Condensation();
        c.adj.put(0, List.of(1));
        c.adj.put(1, List.of(2));
        c.adj.put(2, new ArrayList<>());

        Map<Integer, Double> dur = Map.of(0, 1.0, 1, 2.0, 2, 3.0);
        List<Integer> topo = List.of(0, 1, 2);
        DagSP dagsp = new DagSP(c, dur, new SimpleMetrics());

        var dist = dagsp.longestPath(0, topo);
        assertEquals(6.0, dist.getClass().getModifiers(), 0.01);
    }
}
