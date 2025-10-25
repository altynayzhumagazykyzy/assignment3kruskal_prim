package mst;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.*;

public class Graph {
    List<String> nodes;
    List<Edge> edges;

    public Graph(List<String> nodes, List<Edge> edges) {
        this.nodes = nodes;
        this.edges = edges;
    }

    public static Graph fromJSON(JSONObject json) {
        List<String> nodes = new ArrayList<>();
        JSONArray nodeArray = json.getJSONArray("nodes");
        for (int i = 0; i < nodeArray.length(); i++) {
            nodes.add(nodeArray.getString(i));
        }

        List<Edge> edges = new ArrayList<>();
        JSONArray edgeArray = json.getJSONArray("edges");
        for (int i = 0; i < edgeArray.length(); i++) {
            JSONObject e = edgeArray.getJSONObject(i);
            edges.add(new Edge(e.getString("from"), e.getString("to"), e.getDouble("weight")));
        }

        return new Graph(nodes, edges);
    }

    public JSONObject getStats() {
        JSONObject stats = new JSONObject();
        stats.put("vertices", nodes.size());
        stats.put("edges", edges.size());
        return stats;
    }
}
