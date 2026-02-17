package persistence;

import model.ChoiceSet;
import model.Preference;
import model.Vehicle;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

// based on JsonSerializationDemo; link below
// <github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo>
// Represents a reader that reads choiceSet from JSON data stored in file
public class JsonReader {
    private String sourceFile;
    private Preference preference;
    private ChoiceSet cs;

    // EFFECTS: constructs reader to read from sourceFile file
    public JsonReader(String sourceFile) {
        this.sourceFile = sourceFile;
    }

    // EFFECTS: reads preference and choiceSet from file and returns the choiceSet;
    // throws IOException if an error occurs reading data from file
    public ChoiceSet read() throws IOException {
        String jsonData = readFile(sourceFile);
        JSONObject jsonObject = new JSONObject(jsonData);
        String preferredBrand = jsonObject.getString("preferredBrand");
        int preferredPrice = jsonObject.getInt("preferredPrice");
        int preferredSize = jsonObject.getInt("preferredSize");
        int preferredHorsepower = jsonObject.getInt("preferredHorsepower");
        String preferredCylinderType = jsonObject.getString("preferredCylinder");
        preference = new Preference(preferredBrand, preferredPrice, preferredSize, preferredHorsepower,
                preferredCylinderType);
        return parseChoiceSet(jsonObject);
    }

    // EFFECTS: reads preference from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Preference readPref() throws IOException {
        String jsonData = readFile(sourceFile);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parsePreference(jsonObject);
    }


    // EFFECTS: read sourceFile file as string and returns it
    protected String readFile(String sourceFile) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(sourceFile), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    private ChoiceSet parseChoiceSet(JSONObject jsonObject) {
        cs = new ChoiceSet();
        addVehicles(cs, jsonObject);
        return cs;
    }

    // MODIFIES: preference
    // EFFECTS: parses preference from JSON object and adds them to choiceSet
    private Preference parsePreference(JSONObject jsonObject) {
        String preferredBrand = jsonObject.getString("preferredBrand");
        int preferredPrice = jsonObject.getInt("preferredPrice");
        int preferredSize = jsonObject.getInt("preferredSize");
        int preferredHorsepower = jsonObject.getInt("preferredHorsepower");
        String preferredCylinderType = jsonObject.getString("preferredCylinder");
        preference = new Preference(preferredBrand, preferredPrice, preferredSize, preferredHorsepower,
                preferredCylinderType);
        return preference;
    }

    // MODIFIES: cs
    // EFFECTS: parses vehicles from JSON object and adds them to ChoiceSet
    protected void addVehicles(ChoiceSet cs, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("choiceSet");
        for (Object json: jsonArray) {
            JSONObject nextVehicle = (JSONObject) json;
            addVehicle(cs, nextVehicle);
        }
    }

    // MODIFIES: cs
    // EFFECTS: parses vehicle from JSON object and adds it to ChoiceSet
    private void addVehicle(ChoiceSet cs, JSONObject jsonObject) {
        String modelName = jsonObject.getString("modelName");
        String brandName = jsonObject.getString("brandName");
        int price = jsonObject.getInt("price");
        int amountCanCarry = jsonObject.getInt("amountCanCarry");
        int horsepower = jsonObject.getInt("horsepower");
        String cylinderType = jsonObject.getString("cylinderType");
        Vehicle vehicle = new Vehicle(modelName, brandName, price, amountCanCarry, horsepower, cylinderType);
        cs.add(vehicle);
    }
}
