package data;

import com.google.gson.*;
import java.io.FileReader;
import java.io.IOException;


public class GraphLoader {

    public static Graph loadFromJson(String filePath) {
        Graph g = new Graph();
        Gson gson = new Gson();

        try (FileReader reader = new FileReader(filePath)) {
            JsonObject obj = JsonParser.parseReader(reader).getAsJsonObject();


            if (obj.has("nodes")) {
                for (JsonElement e : obj.getAsJsonArray("nodes")) {
                    JsonObject node = e.getAsJsonObject();
                    String id = node.get("id").getAsString();
                    double duration = node.has("duration") ? node.get("duration").getAsDouble() : 1.0;
                    g.addNode(id, duration);
                }
            }

            if (obj.has("edges")) {
                for (JsonElement e : obj.getAsJsonArray("edges")) {
                    JsonObject edge = e.getAsJsonObject();
                    String from = edge.get("from").getAsString();
                    String to = edge.get("to").getAsString();
                    g.addEdge(from, to);
                }
            }

        } catch (IOException e) {
            System.err.println(" Error reading JSON file: " + e.getMessage());
        }

        return g;
    }
}
