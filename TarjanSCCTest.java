package graph.tests;

import data.Graph;
import graph.scc.TarjanSCC;
import metrics.SimpleMetrics;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TarjanSCCTest {

    @Test
    public void testSingleCycleSCC() {
        Graph g = new Graph();
        g.addNode("A", 1);
        g.addNode("B", 1);
        g.addNode("C", 1);
        g.addEdge("A", "B");
        g.addEdge("B", "C");
        g.addEdge("C", "A");

        TarjanSCC scc = new TarjanSCC(g, new SimpleMetrics());
        List<List<String>> comps = scc.run();

        assertEquals(1, comps.size());
        assertTrue(comps.get(0).containsAll(List.of("A", "B", "C")));
    }

    @Test
    public void testTwoSCCs() {
        Graph g = new Graph();
        g.addNode("A", 1);
        g.addNode("B", 1);
        g.addNode("C", 1);
        g.addNode("D", 1);
        g.addEdge("A", "B");
        g.addEdge("B", "A");
        g.addEdge("C", "D");
        g.addEdge("D", "C");

        TarjanSCC scc = new TarjanSCC(g, new SimpleMetrics());
        List<List<String>> comps = scc.run();

        assertEquals(2, comps.size());
    }
}
