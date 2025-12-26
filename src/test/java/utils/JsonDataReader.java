package utils;

// import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class JsonDataReader {

    private JsonObject jsonData;

    // Constructor: otomatis baca file JSON saat class dibuat
    public JsonDataReader(String filePath) {
        try {
            FileReader reader = new FileReader(filePath);

            // Parse file JSON jadi JsonObject
            this.jsonData = JsonParser.parseReader(reader).getAsJsonObject();

        } catch (FileNotFoundException e) {
            throw new RuntimeException("JSON File not found at path: " + filePath);
        }
    }

    // Ambil data level 1: contoh getString("username")
    public String getString(String key) {
        return jsonData.get(key).getAsString();
    }

    public int getInt(String key) {
        return jsonData.get(key).getAsInt();
    }

    public boolean getBoolean(String key) {
        return jsonData.get(key).getAsBoolean();
    }

    // Ambil object di dalam JSON (nested object)
    public JsonObject getObject(String key) {
        return jsonData.getAsJsonObject(key);
    }

}
