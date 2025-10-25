package mst;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.*;

public class Prim {
    public static class Result {
        List<Edge> mstEdges = new ArrayList<>();
        double totalCost = 0;
        int operations = 0;

        public JSONObject toJSON(double timeMs) {
            JSONObject obj = new JSONObject();
            JSONArray arr = new JSONArray();
            for (Edge e : mstEdges) {
                JSONObject je = new JSONObject();
                je.put("from", e.from);
                je.put("to", e.to);
                je.put("weight", e.weight);
                arr.put(je);
            }
            obj.put("mst_edges", arr);
            obj.put("total_cost", totalCost);
            obj.put("operations_count", operations);
            obj.put("execution_time_ms", timeMs);
            return obj;
        }
    }

    public static Result run(Graph graph, boolean printSteps) {
        Result result = new Result();
        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>();

        String start = graph.nodes.get(0);
        visited.add(start);
        for (Edge e : graph.edges)
            if (e.from.equals(start) || e.to.equals(start)) pq.add(e);

        while (!pq.isEmpty() && result.mstEdges.size() < graph.nodes.size() - 1) {
            Edge edge = pq.poll();
            result.operations++;

            String next = null;
            if (visited.contains(edge.from) && !visited.contains(edge.to))
                next = edge.to;
            else if (visited.contains(edge.to) && !visited.contains(edge.from))
                next = edge.from;

            if (next != null) {
                visited.add(next);
                result.mstEdges.add(edge);
                result.totalCost += edge.weight;
                if (printSteps) System.out.println("Selected edge: " + edge);

                for (Edge e : graph.edges)
                    if ((e.from.equals(next) && !visited.contains(e.to)) ||
                            (e.to.equals(next) && !visited.contains(e.from)))
                        pq.add(e);
            }
        }
        return result;
    }
}
