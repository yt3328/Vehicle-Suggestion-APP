package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {

    private Vehicle testE63s;
    private Vehicle testRS7;

    @BeforeEach
    public void setUp() {
        testE63s = new Vehicle("E63s", "Mercedes Benz", 148995, 5, 603,
                "V8");
        testRS7 = new Vehicle("RS7", "Audi", 131700, 5, 591,
                "V8");
    }

    @Test
    public void testConstructor() {
        assertEquals("Mercedes Benz", testE63s.getBrandName());
        assertEquals("Audi", testRS7.getBrandName());
        assertEquals("E63s", testE63s.getModelName());
        assertEquals("RS7", testRS7.getModelName());
        assertEquals("Mercedes Benz", testE63s.getBrandName());
        assertEquals("Audi", testRS7.getBrandName());
        assertEquals(148995, testE63s.getPrice());
        assertEquals(131700, testRS7.getPrice());
        assertEquals(5, testE63s.getAmountCanCarry());
        assertEquals(5, testRS7.getAmountCanCarry());
        assertEquals(603, testE63s.getHorsepower());
        assertEquals(591, testRS7.getHorsepower());
        assertEquals("V8", testE63s.getCylinderType());
        assertEquals("V8", testRS7.getCylinderType());
    }
}
