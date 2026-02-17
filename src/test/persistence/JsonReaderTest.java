package persistence;

import model.ChoiceSet;
import model.Preference;
import model.Vehicle;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

// based on JsonSerializationDemo; link below
// <github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo>
public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            ChoiceSet cs = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
        }
    }

    @Test
    void testReaderEmptyWorkRoom() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyChoiceSet.json");
        try {
            Preference preference = reader.readPref();
            ChoiceSet cs = reader.read();
            assertEquals(0, cs.length());
        } catch (IOException e) {
            fail("Cannot read from file");
        }
    }

    @Test
    void testReaderGeneralWorkRoom() {
        JsonReader reader = new JsonReader("./data/testReadGeneralChoiceSet.json");
        try {
            Preference preference = reader.readPref();
            ChoiceSet cs = reader.read();
            List<Vehicle> Vehicles = Collections.unmodifiableList(cs);
            assertEquals(1, Vehicles.size());
            checkPreference("MB", 105000, 5, 420,
                    "I6", preference);
            checkVehicle("E53", "MB", 104210, 5, 429, "I6",
                    Vehicles.get(0));
        } catch (IOException e) {
            fail("Cannot read from file");
        }
    }

    @Test
    void testReaderMoreGeneralWorkRoom() {
        JsonReader reader = new JsonReader("./data/testReadMoreGeneralChoiceSet.json");
        try {
            Preference preference = reader.readPref();
            ChoiceSet cs = reader.read();
            List<Vehicle> Vehicles = Collections.unmodifiableList(cs);
            assertEquals(2, Vehicles.size());
            checkPreference("MB", 105000, 5, 420,
                    "I6", preference);
            checkVehicle("E53", "MB", 104210, 5, 429, "I6",
                    Vehicles.get(0));
            checkVehicle("M4", "BMW", 105000, 5, 453, "I6",
                    Vehicles.get(1));
        } catch (IOException e) {
            fail("Cannot read from file");
        }
    }
}
