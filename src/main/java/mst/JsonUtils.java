package mst;

import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonUtils {
    public static JSONObject readJSON(String path) throws Exception {
        String content = Files.readString(Paths.get(path));
        return new JSONObject(content);
    }
}
