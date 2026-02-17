package persistence;

import model.Preference;
import model.Vehicle;

import static org.junit.jupiter.api.Assertions.assertEquals;

// based on JsonSerializationDemo; link below
// <github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo>
public class JsonTest {
    protected void checkVehicle(String modelName, String brandName, int price, int size,
                                int horsepower, String cylinderType, Vehicle vehicle) {
        assertEquals(modelName, vehicle.getModelName());
        assertEquals(brandName, vehicle.getBrandName());
        assertEquals(price, vehicle.getPrice());
        assertEquals(size, vehicle.getAmountCanCarry());
        assertEquals(horsepower, vehicle.getHorsepower());
        assertEquals(cylinderType, vehicle.getCylinderType());
    }

    protected void checkPreference(String preferredBrand, int preferredPrice, int preferredSize,
                                   int preferredHorsepower, String preferredCylinderType, Preference preference) {
        assertEquals(preferredBrand, preference.getPreferredBrand());
        assertEquals(preferredPrice, preference.getPreferredPrice());
        assertEquals(preferredSize, preference.getPreferredSize());
        assertEquals(preferredHorsepower, preference.getPreferredHorsepower());
        assertEquals(preferredCylinderType, preference.getPreferredCylinder());
    }
}
