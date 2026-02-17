package persistence;

import org.json.JSONObject;

// based on JsonSerializationDemo; link below
// <github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo>
public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
