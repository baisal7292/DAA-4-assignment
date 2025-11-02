package data;

import com.google.gson.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class JsonLoader {

    public static Graph load(Path path) throws IOException {
        String s = Files.readString(path);
        JsonElement je = JsonParser.parseString(s);
        JsonObject jo = je.getAsJsonObject();

        Graph g = new Graph();

        if (jo.has("nodes")) {
            for (JsonElement ne : jo.getAsJsonArray("nodes")) {
                JsonObject no = ne.getAsJsonObject();
                String id = no.get("id").getAsString();
                double dur = no.has("duration") ? no.get("duration").getAsDouble() : 1.0;
                g.addNode(id, dur);
            }
        }

        if (jo.has("edges")) {
            for (JsonElement ee : jo.getAsJsonArray("edges")) {
                JsonObject eo = ee.getAsJsonObject();
                String from = eo.get("from").getAsString();
                String to = eo.get("to").getAsString();
                g.addEdge(from, to);
            }
        }

        return g;
    }
}
