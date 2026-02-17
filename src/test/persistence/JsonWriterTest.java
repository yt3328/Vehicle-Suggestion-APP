package persistence;

import model.ChoiceSet;
import model.Preference;
import model.Vehicle;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

// based on JsonSerializationDemo; link below
// <github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo>
public class JsonWriterTest extends JsonTest {
    private Preference preference;
    private Preference preference1;
    private Preference testPreference;

    @Test
    void testWriterInvalidFile() {
        try {
            ChoiceSet cs = new ChoiceSet();
            testPreference = new Preference("MB", 105000, 5, 420, "I6");
            JsonWriter writer = new JsonWriter("./data/my\0illegal:filename.json");
            writer.open();
            writer.writeBoth(cs, testPreference);
            fail("IOException was expected");
        } catch (IOException e) {
        }
    }

    @Test
    void testWriterEmptyChoiceSet() {
        try {
            preference = new Preference("MB", 105000, 5, 420, "I6");
            ChoiceSet cs = new ChoiceSet();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyChoiceSet.json");
            writer.open();
            writer.writeBoth(cs, preference);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyChoiceSet.json");
            cs = reader.read();
            assertEquals(0, cs.length());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriteGeneralWorkroom() {
        try {
            preference1 = new Preference("MB", 105000, 5, 420, "I6");
            ChoiceSet cs = new ChoiceSet();
            cs.addVehicle(new Vehicle("E53", "MB", 104210, 5, 429,
                    "I6"), preference1);
            cs.addVehicle(new Vehicle("M4", "BMW", 105000, 5, 450,
                    "I6"), preference1);
            cs.add(new Vehicle("E53", "MB", 104210, 5, 429,
                    "I6"));
            cs.add(new Vehicle("M4", "BMW", 105000, 5, 450,
                    "I6"));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralChoiceSet.json");
            writer.open();
            writer.writeBoth(cs, preference1);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralChoiceSet.json");
            cs = reader.read();
            List<Vehicle> vehicles = Collections.unmodifiableList(cs);
            assertEquals(2, vehicles.size());
            checkVehicle("E53", "MB", 104210, 5, 429, "I6",
                    vehicles.get(0));
            checkPreference("MB", 105000, 5, 420,
                    "I6", preference1);
            checkVehicle("M4", "BMW", 105000, 5, 450,
                    "I6", vehicles.get(1));
        } catch (IOException e) {
            fail("Cannot read from file");
        }
    }
}
