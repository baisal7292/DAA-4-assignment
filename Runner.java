package App;

import data.Graph;
import data.JsonLoader;
import graph.scc.TarjanSCC;
import graph.scc.CondensationBuilder;
import graph.scc.CondensationBuilder.Condensation;
import graph.topo.KahnTopo;
import graph.dagsp.DagSP;
import metrics.SimpleMetrics;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Runner {
    public static void main(String[] args) {
        Path dir = Paths.get("src/main/data");

        if (!Files.exists(dir)) {
            System.out.println("❌ Folder not found: " + dir.toAbsolutePath());
            return;
        }

        try {
            Files.list(dir)
                    .filter(path -> path.toString().endsWith(".json"))
                    .forEach(Runner::processJsonFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void processJsonFile(Path path) {
        System.out.println("\n==============================");
        System.out.println(" Processing file: " + path.getFileName());
        System.out.println("==============================");

        try {
            Graph g = JsonLoader.load(path);
            System.out.println("Loaded graph from JSON: " + g.getAdj());

            SimpleMetrics metrics = new SimpleMetrics();
            TarjanSCC scc = new TarjanSCC(g, metrics);
            List<List<String>> comps = scc.run();
            System.out.println("SCC components: " + comps);

            Condensation condensation = CondensationBuilder.build(g, comps);
            System.out.println("Condensation graph: " + condensation.adj);

            KahnTopo topo = new KahnTopo(condensation, metrics);
            List<Integer> order = topo.run();
            System.out.println("Topological order: " + order);

            if (order.isEmpty()) {
                System.out.println("⚠ Topological order is empty — nothing to process.");
                return;
            }

            Map<Integer, Double> compDuration = new HashMap<>();
            Random rand = new Random();
            for (Integer c : condensation.adj.keySet()) {
                compDuration.put(c, 1.0 + rand.nextDouble() * 10);
            }
            System.out.println("Component durations: " + compDuration);

            DagSP dagsp = new DagSP(condensation, compDuration, metrics);
            DagSP.PathResult result = dagsp.longestPath(0, order);

            System.out.println("Longest path length: " + result.length());
            System.out.println("Path: " + result.reconstruct(order.get(0), result.sink()));

        } catch (Exception e) {
            System.out.println(" Error processing " + path.getFileName() + ": " + e.getMessage());
            e.printStackTrace();
        }
    }
}
