package graph.topo;

import data.Graph;
import graph.scc.CondensationBuilder.Condensation;
import metrics.Metrics;
import java.util.*;

public class KahnTopo {
    private Condensation c = new Condensation();
    private Metrics metrics = null;
    private Graph graph;

    public KahnTopo(Condensation c, Metrics metrics){ this.c = c; this.metrics = metrics; }

    public KahnTopo() {
    }

    public List<Integer> run(){
        metrics.startTimer();
        Map<Integer, Integer> indeg = new HashMap<>();
        for(Integer u : c.adj.keySet()) indeg.put(u, 0);
        for(Integer u : c.adj.keySet()){
            for(Integer v : c.adj.get(u)) indeg.put(v, indeg.getOrDefault(v,0)+1);
        }
        Deque<Integer> q = new ArrayDeque<>();
        for(Map.Entry<Integer,Integer> e : indeg.entrySet()) if(e.getValue()==0) q.add(e.getKey());
        List<Integer> topo = new ArrayList<>();
        while(!q.isEmpty()){
            metrics.inc("kahn_pops");
            int u = q.poll();
            topo.add(u);
            for(Integer v : c.adj.getOrDefault(u, List.of())){
                indeg.put(v, indeg.get(v)-1);
                if(indeg.get(v)==0) q.add(v);
            }
        }
        metrics.stopTimer();
        return topo;
    }
}
