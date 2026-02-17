package model;

import org.json.JSONObject;
import persistence.Writable;

// Represents a vehicle having a model name, brand name, price, amount of people can be seated, horsepower and cylinders
public class Vehicle implements Writable {
    private String modelName;
    private String brandName;     // brand of the vehicle
    private int price;            // price of the vehicle
    private int amountCanCarry;   // amount of people can be seated in the vehicle
    private int horsepower;       // horsepower data of the vehicle
    private String cylinderType;  // cylinder of the vehicle

    /*
     * REQUIRES: modelName and brandName have non-zero lengths AND price, amountCanCarry,
     *           horsePower and cylinderType are all required
     * EFFECTS: name of the model is set to modelName; name of the brand is set to
     *          brandName; price is a positive integer that presents the cost of the
     *          vehicle; amountCanCarry is a positive integer that represents the amount
     *          of people that the vehicle can carry, horsePower is the horsepower data of
     *          the vehicle, every vehicle has a unique value of horsepower and cylinderType
     *          is the name of the cylinder of the vehicle
     */
    public Vehicle(String modelName, String brandName, int price, int size, int horsepower, String cylinderType) {
        this.modelName = modelName;
        this.brandName = brandName;
        this.price = price;
        this.amountCanCarry = size;
        this.horsepower = horsepower;
        this.cylinderType = cylinderType;
    }

    // getters
    public String getModelName() {
        return this.modelName;
    }

    public String getBrandName() {
        return this.brandName;
    }

    public int getPrice() {
        return this.price;
    }

    public int getAmountCanCarry() {
        return this.amountCanCarry;
    }

    public int getHorsepower() {
        return this.horsepower;
    }

    public String getCylinderType() {
        return this.cylinderType;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("modelName", modelName);
        json.put("brandName", brandName);
        json.put("price", price);
        json.put("amountCanCarry", amountCanCarry);
        json.put("horsepower", horsepower);
        json.put("cylinderType", cylinderType);
        return json;
    }
}
