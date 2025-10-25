package mst;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.*;

public class Kruskal {
    public static class Result {
        List<Edge> mstEdges = new ArrayList<>();
        double totalCost = 0;
        int operations = 0;

        public JSONObject toJSON(double timeMs) {
            JSONObject obj = new JSONObject();
            JSONArray edgesArr = new JSONArray();
            for (Edge e : mstEdges) {
                JSONObject je = new JSONObject();
                je.put("from", e.from);
                je.put("to", e.to);
                je.put("weight", e.weight);
                edgesArr.put(je);
            }
            obj.put("mst_edges", edgesArr);
            obj.put("total_cost", totalCost);
            obj.put("operations_count", operations);
            obj.put("execution_time_ms", timeMs);
            return obj;
        }
    }

    public static Result runKruskal(Graph graph) {
        Result result = new Result();
        DisjointSet ds = new DisjointSet();

        for (String node : graph.nodes)
            ds.makeSet(node);

        List<Edge> sortedEdges = new ArrayList<>(graph.edges);
        Collections.sort(sortedEdges);

        for (Edge edge : sortedEdges) {
            result.operations++;
            String rootA = ds.find(edge.from);
            String rootB = ds.find(edge.to);
            if (!rootA.equals(rootB)) {
                ds.union(rootA, rootB);
                result.mstEdges.add(edge);
                result.totalCost += edge.weight;
            }
        }
        return result;
    }
}
