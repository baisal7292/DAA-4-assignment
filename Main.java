package App;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import com.google.gson.*;
import data.*;

import java.time.Duration;
import java.time.Instant;

public class Main {
    public static void main(String[] args) {
        String folderPath = "src/main/data";
        File folder = new File(folderPath);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".json"));

        if (files == null || files.length == 0) {
            System.out.println("❌ Folder not found or contains no JSON files: " + folder.getAbsolutePath());
            return;
        }

        String csvPath = "src/main/results_summary.csv";
        try (FileWriter writer = new FileWriter(csvPath)) {
            writer.write("File,Nodes,Edges,SCC_Count,LongestPathLength,Time_ms,Path\n");

            System.out.println("--- Graph Processing Summary ---\n");

            for (File file : files) {
                System.out.println(" Processing: " + file.getName());
                Instant start = Instant.now();

                Graph g = GraphLoader.loadFromJson(file.getPath());
                int nodeCount = g.getAdjList().size();
                int edgeCount = g.getEdgeCount();

                List<List<String>> scc = SCCFinder.findSCC(g);
                List<String> longestPath = LongestPathFinder.findLongestPath(g);
                double longestLength = PathUtils.calculateLength(longestPath);

                Instant end = Instant.now();
                long timeMs = Duration.between(start, end).toMillis();

                System.out.printf("Nodes: %d | Edges: %d | SCCs: %d | Longest Path: %.3f | Time: %d ms%n",
                        nodeCount, edgeCount, scc.size(), longestLength, timeMs);
                System.out.println(" Path: " + longestPath);
                System.out.println("---------------------------------------------");


                writer.write(String.format("%s,%d,%d,%d,%.3f,%d,%s\n",
                        file.getName(), nodeCount, edgeCount, scc.size(), longestLength, timeMs, longestPath));
            }

            System.out.println("\n All results saved to: " + csvPath);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
