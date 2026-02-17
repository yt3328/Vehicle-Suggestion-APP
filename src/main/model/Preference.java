package model;

// Represents preferences that the user have when deciding which model of car to purchase, having a preferred brand,
// preferred price, preferred size, horsepower requirement and preferred cylinder type.
public class Preference {
    private String preferredBrand;      // the brand that is preferred
    private int preferredPrice;         // the price that is preferred
    private int preferredSize;          // the amount of seats that is preferred
    private int preferredHorsepower;    // the amount of horsepower that is preferred
    private String preferredCylinder;   // the cylinder type that is preferred

    /*
     * REQUIRES: preferredBrand and preferredCylinder has a non-zero length
     * AND preferredPrice, preferredSize and preferredHorsePower has a value
     * that is larger than 0
     * EFFECTS: the brand that is preferred is set to preferredBrand, the price
     * that is preferred is set to preferredPrice, the amount of seats that is
     * preferred is set to preferredSize, and the amount of horsepower that is
     * preferred is set to preferredHorsepower, and the preferred cylinder type
     * is set to preferredCylinder
     */
    public Preference(String brand, int price, int size, int horsepower, String cylinder) {
        this.preferredBrand = brand;
        this.preferredPrice = price;
        this.preferredSize = size;
        this.preferredHorsepower = horsepower;
        this.preferredCylinder = cylinder;
    }

    public String getPreferredBrand() {
        return preferredBrand;
    }

    public int getPreferredPrice() {
        return preferredPrice;
    }

    public int getPreferredSize() {
        return preferredSize;
    }

    public int getPreferredHorsepower() {
        return preferredHorsepower;
    }

    public String getPreferredCylinder() {
        return preferredCylinder;
    }

    // REQUIRES: newBrand and newCylinder has a non-zero length
    //           AND newPrice, newSize and newHorsepower has a value
    //           that is larger than 0
    // EFFECTS:  the brand that is preferred is changed to newBrand, the price
    //           that is preferred is set to newPrice, the amount of seats that is
    //           preferred is set to newSize, and the amount of horsepower that is
    //           preferred is set to newHorsepower, and the preferred cylinder type
    //           is set to newCylinder
    public void changePreference(String newBrand, int newPrice, int newSize, int newHorsepower, String newCylinder) {
        this.preferredBrand = newBrand;
        this.preferredPrice = newPrice;
        this.preferredSize = newSize;
        this.preferredHorsepower = newHorsepower;
        this.preferredCylinder = newCylinder;
    }

    // EFFECTS: increase the preferredHorsepower of a preference by 0
    public void preferenceHelper(Preference preference) {
        preference.preferredHorsepower = preference.getPreferredHorsepower() + 0;
        EventLog.getInstance().logEvent(new Event("User created their preference"));
    }
}
