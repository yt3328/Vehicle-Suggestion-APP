package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChoiceSetTest {

    private ChoiceSet testChoiceList1;
    private ChoiceSet testChoiceList2;
    private ChoiceSet testChoiceList3;
    private ChoiceSet testChoiceList4;
    private ChoiceSet testChoiceList5;
    private Vehicle testE53;
    private Vehicle testE53s;
    private Vehicle testE53e;
    private Vehicle testX3;
    private Vehicle testIS350;
    private Vehicle testM4;
    private Vehicle testGLC350;
    private Preference testPreference1;
    private Preference testPreference2;
    private Preference testPreference3;
    private Preference testPreference4;
    private Preference testPreference5;

    @BeforeEach
    public void setUp() {
        testChoiceList1 = new ChoiceSet();
        testChoiceList2 = new ChoiceSet();
        testChoiceList3 = new ChoiceSet();
        testChoiceList4 = new ChoiceSet();
        testChoiceList5 = new ChoiceSet();
        testE53 = new Vehicle("E53", "Mercedes Benz", 104210,5, 429,
                "I6");
        testE53s = new Vehicle("E53s", "Mercedes Benz", 120000,5, 429,
                "I6");
        testE53e = new Vehicle("E53e", "Mercedes Benz", 104210,5, 450,
                "I6");
        testX3 = new Vehicle("X3", "BMW", 54300, 5, 280, "V6");
        testIS350 = new Vehicle("IS350", "Lexus", 54200, 5, 311,
                "V6");
        testM4 = new Vehicle("M4", "BMW", 105000,5, 453, "I6");
        testGLC350 = new Vehicle("GLC350", "Mercedes Benz", 52895, 7, 278,
                "V6");
        testPreference1 = new Preference("Mercedes Benz", 105000, 5, 420, "I6");
        testPreference2 = new Preference("Lexus", 55000, 5, 275, "V6");
        testPreference3 = new Preference("Porsche", 155000, 5, 400, "I6");
        testPreference4 = new Preference("Porsche", 105000, 7, 400, "I6");
        testPreference5 = new Preference("Porsche", 105000, 5, 400, "V6");
    }

    @Test
    public void testConstructor() {
        assertTrue(testChoiceList1.isEmpty());
    }

    @Test
    public void testAddVehicle() {
        assertFalse(testChoiceList1.addVehicle(testX3, testPreference1));
        assertFalse(testChoiceList1.addVehicle(testIS350, testPreference1));
        assertTrue(testChoiceList1.addVehicle(testE53, testPreference1));
        assertTrue(testChoiceList1.doesContain(testE53));
        assertTrue(testChoiceList1.addVehicle(testM4, testPreference1));
        assertTrue(testChoiceList2.addVehicle(testX3, testPreference2));
        assertTrue(testChoiceList2.addVehicle(testIS350, testPreference2));
        assertFalse(testChoiceList1.addVehicle(testE53, testPreference2));
        assertFalse(testChoiceList1.addVehicle(testM4, testPreference2));
        assertEquals(2, testChoiceList1.length());
        assertFalse(testChoiceList3.addVehicle(testE53, testPreference3));
        assertFalse(testChoiceList4.addVehicle(testE53, testPreference4));
    }

    @Test
    public void testRemoveVehicle() {
        assertTrue(testChoiceList1.addVehicle(testE53, testPreference1));
        assertTrue(testChoiceList1.addVehicle(testM4, testPreference1));
        assertEquals(2, testChoiceList1.length());
        assertTrue(testChoiceList1.removeVehicle(testE53));
        assertEquals(1, testChoiceList1.length());
        assertFalse(testChoiceList1.doesContain(testE53));
        assertTrue(testChoiceList1.removeVehicle(testM4));
        assertEquals(0, testChoiceList1.length());
        assertFalse(testChoiceList1.removeVehicle(testIS350));
        assertFalse(testChoiceList2.removeVehicle(testX3));
        assertFalse(testChoiceList1.removeVehicle(testE53s));
        assertFalse(testChoiceList1.removeVehicle(testE53e));
        assertEquals(0, testChoiceList1.length());
    }

    @Test
    public void testCompareVehicles() {
        assertTrue(testChoiceList1.addVehicle(testE53, testPreference1));
        assertTrue(testChoiceList1.addVehicle(testM4, testPreference1));
        testChoiceList1.compareVehicles(testE53, testM4);
        assertEquals(1, testChoiceList1.length());
        assertTrue(testChoiceList1.doesContain(testM4));
        assertFalse(testChoiceList1.doesContain(testE53));
        assertTrue(testChoiceList2.addVehicle(testX3, testPreference2));
        assertTrue(testChoiceList2.addVehicle(testIS350, testPreference2));
        testChoiceList2.compareVehicles(testIS350, testX3);
        assertTrue(testChoiceList2.doesContain(testIS350));
        assertFalse(testChoiceList2.doesContain(testX3));
        assertEquals(1, testChoiceList2.length());
    }

    @Test
    public void testPrioritizePreferencePrice() {
        assertTrue(testChoiceList1.addVehicle(testE53, testPreference1));
        assertTrue(testChoiceList1.addVehicle(testM4, testPreference1));
        testChoiceList1.prioritizePreference(testE53, testM4, "preferredPrice");
        assertEquals(1, testChoiceList1.length());
        assertTrue(testChoiceList2.addVehicle(testX3, testPreference2));
        assertTrue(testChoiceList2.addVehicle(testIS350, testPreference2));
        testChoiceList2.prioritizePreference(testX3, testIS350, "preferredPrice");
        assertEquals(1, testChoiceList2.length());
    }

    @Test
    public void testPrioritizePreferenceHorsepower() {
        assertTrue(testChoiceList1.addVehicle(testE53, testPreference1));
        assertTrue(testChoiceList1.addVehicle(testM4, testPreference1));
        testChoiceList1.prioritizePreference(testE53, testM4, "preferredHorsepower");
        assertEquals(1, testChoiceList1.length());
        assertTrue(testChoiceList2.addVehicle(testX3, testPreference2));
        assertTrue(testChoiceList2.addVehicle(testIS350, testPreference2));
        testChoiceList2.prioritizePreference(testIS350, testX3, "preferredHorsepower");
        assertEquals(1, testChoiceList2.length());
    }

    @Test
    public void testPrioritizePreferenceSize() {
        assertTrue(testChoiceList1.addVehicle(testE53, testPreference1));
        assertTrue(testChoiceList1.addVehicle(testM4, testPreference1));
        testChoiceList1.prioritizePreference(testE53, testM4, "preferredSize");
        assertEquals(2, testChoiceList1.length());
        assertTrue(testChoiceList2.addVehicle(testX3, testPreference2));
        assertTrue(testChoiceList2.addVehicle(testIS350, testPreference2));
        testChoiceList2.prioritizePreference(testIS350, testX3, "preferredSize");
        assertEquals(2, testChoiceList2.length());
        assertTrue(testChoiceList2.addVehicle(testGLC350, testPreference2));
        testChoiceList2.prioritizePreference(testGLC350, testX3, "preferredSize");
        assertEquals(2, testChoiceList2.length());
        testChoiceList2.prioritizePreference(testIS350, testGLC350, "preferredSize");
        assertEquals(1, testChoiceList2.length());
    }

    @Test
    public void testLength() {
        assertEquals(0, testChoiceList1.length());
        assertTrue(testChoiceList1.addVehicle(testE53, testPreference1));
        assertTrue(testChoiceList1.addVehicle(testM4, testPreference1));
        assertEquals(2, testChoiceList1.length());
        assertTrue(testChoiceList1.removeVehicle(testE53));
        assertEquals(1, testChoiceList1.length());
    }

    @Test
    public void testDoesContain() {
        assertTrue(testChoiceList1.addVehicle(testE53, testPreference1));
        assertTrue(testChoiceList1.addVehicle(testM4, testPreference1));
        assertTrue(testChoiceList1.doesContain(testE53));
        assertTrue(testChoiceList1.doesContain(testM4));
        assertFalse(testChoiceList1.doesContain(testE53e));
    }
}