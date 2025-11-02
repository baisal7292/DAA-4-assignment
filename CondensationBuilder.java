package graph.scc;

import data.Graph;
import java.util.*;

public class CondensationBuilder {

    public static class Condensation {
        public final Map<Integer, List<Integer>> adj = new HashMap<>();
        public final Map<String, Integer> nodeToComp = new HashMap<>();
    }

    public static Condensation build(Graph g, List<List<String>> components){
        Condensation c = new Condensation();
        for(int i=0;i<components.size();i++){
            c.adj.put(i, new ArrayList<>());
            for(String node : components.get(i)) c.nodeToComp.put(node, i);
        }
        Set<String> seenEdges = new HashSet<>();
        for(int i=0;i<components.size();i++){
            for(String u : components.get(i)){
                for(String v : g.getAdj().getOrDefault(u, List.of())){
                    int cv = c.nodeToComp.get(v);
                    if(i != cv){
                        String key = i + "->" + cv;
                        if(seenEdges.add(key)){
                            c.adj.get(i).add(cv);
                        }
                    }
                }
            }
        }
        return c;
    }
}
