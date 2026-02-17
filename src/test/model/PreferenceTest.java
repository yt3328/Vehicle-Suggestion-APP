package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PreferenceTest {

    private Preference testPreference;

    @BeforeEach
    public void setUp() {
        testPreference = new Preference("Mercedes Benz", 120000, 7, 400, "V6");
    }

    @Test
    public void testConstructor() {
        assertEquals("Mercedes Benz", testPreference.getPreferredBrand());
        assertEquals(120000, testPreference.getPreferredPrice());
        assertEquals(7, testPreference.getPreferredSize());
        assertEquals(400, testPreference.getPreferredHorsepower());
        assertEquals("V6", testPreference.getPreferredCylinder());
    }

    @Test
    public void testChangePreference() {
        testPreference.changePreference("BMW", 130000, 5, 500,
                "V8");
        assertEquals("BMW", testPreference.getPreferredBrand());
        assertEquals(130000, testPreference.getPreferredPrice());
        assertEquals(5, testPreference.getPreferredSize());
        assertEquals(500, testPreference.getPreferredHorsepower());
        assertEquals("V8", testPreference.getPreferredCylinder());
    }
}
