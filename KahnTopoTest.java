package graph.tests;

import graph.scc.CondensationBuilder;
import graph.topo.KahnTopo;
import metrics.SimpleMetrics;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class KahnTopoTest {

    @Test
    public void testSimpleTopo() {
        CondensationBuilder.Condensation c = new CondensationBuilder.Condensation();
        c.adj.put(0, List.of(1, 2));
        c.adj.put(1, List.of(3));
        c.adj.put(2, List.of(3));
        c.adj.put(3, new ArrayList<>());

        KahnTopo topo = new KahnTopo(c, new SimpleMetrics());
        List<Integer> order = topo.run();

        assertTrue(order.indexOf(0) < order.indexOf(1));
        assertTrue(order.indexOf(0) < order.indexOf(2));
        assertTrue(order.indexOf(1) < order.indexOf(3));
        assertTrue(order.indexOf(2) < order.indexOf(3));
    }
}
