package mst;

import org.json.JSONArray;
import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        try {
            JSONObject input = JsonUtils.readJSON("src/main/resources/input_graphs.json");
            JSONArray graphs = input.getJSONArray("graphs");

            JSONArray results = new JSONArray();

            for (int i = 0; i < graphs.length(); i++) {
                JSONObject graphData = graphs.getJSONObject(i);
                Graph graph = Graph.fromJSON(graphData);
                int id = graphData.getInt("id");

                long startK = System.nanoTime();
                Kruskal.Result kruskal = Kruskal.runKruskal(graph);
                double timeK = (System.nanoTime() - startK) / 1_000_000.0;

                long startP = System.nanoTime();
                Prim.Result prim = Prim.run(graph, true);
                double timeP = (System.nanoTime() - startP) / 1_000_000.0;

                JSONObject entry = new JSONObject();
                entry.put("graph_id", id);
                entry.put("input_stats", graph.getStats());
                entry.put("kruskal", kruskal.toJSON(timeK));
                entry.put("prim", prim.toJSON(timeP));
                entry.put("check", Math.abs(kruskal.totalCost - prim.totalCost) < 1e-6 ?
                        "✅ MST costs match" : "❌ mismatch");

                results.put(entry);
            }

            JSONObject output = new JSONObject();
            output.put("results", results);
            Files.writeString(Paths.get("src/main/resources/output_results.json"), output.toString(4));

            System.out.println("✅ Results saved to output_results.json");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
