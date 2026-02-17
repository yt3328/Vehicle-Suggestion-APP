package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

import java.util.LinkedList;

// Represents a set of potential choices of vehicles to purchase, meeting the preferred requirements
public class ChoiceSet extends LinkedList<Vehicle> implements Writable {
    private LinkedList<Vehicle> choiceList;

    // EFFECTS: Initializes each newly created ChoiceSet as an empty queue
    public ChoiceSet() {
        choiceList = new LinkedList<Vehicle>();
    }

    // REQUIRES: The ChoiceSet does not already contain the same model of vehicle as the one vehicle
    //           that is trying to be added
    // MODIFIES: this
    // EFFECTS:  if the vehicle that is trying to be added meets the user's requirement (the preferred price
    //           is no more than 5000 larger than the actual price of the vehicle, the preferredSize is smaller
    //           or equal to the actual size, the actual Horsepower is no more than 50 larger than the actual
    //           Horsepower), add the potential vehicle to purchase to the end of the ChoiceSet, and return true
    //           - else if the vehicle that is trying to be added does not meet the user's requirement, return false.
    public boolean addVehicle(Vehicle v, Preference p) {
        boolean result = false;
        if (p.getPreferredPrice() - v.getPrice() <= 5000 && p.getPreferredSize() <= v.getAmountCanCarry()
                && v.getHorsepower() - p.getPreferredHorsepower() <= 50) {
            this.choiceList.add(v);
            EventLog.getInstance().logEvent(new Event("Added Vehicle: " + v.getModelName()));
            result = true;
        }
        return result;
    }

    // MODIFIES: this
    // EFFECTS: if the vehicle that is trying to be removed is contained in the ChoiceSet, the vehicle will
    //          be removed, and it will return true - else if the vehicle that is trying to be removed does not
    //          exist in the ChoiceSet, return false.
    public boolean removeVehicle(Vehicle veh) {
        if (doesContain(veh)) {
            choiceList.remove(veh);
            return true;
        } else {
            return false;
        }
    }

    // REQUIRES: both v and c are contained in choiceList AND their price and horsepower cannot be equal
    // MODIFIES: this
    // EFFECTS: compare two vehicles based on their price and horsepower, a vehicle wins the comparison
    //          if the value of its price/horsepower is comparatively smaller, after the comparison,
    //          remove the one that loses in the comparison - else if they are comparable, nothing happens
    public void compareVehicles(Vehicle v, Vehicle c) {
        int judge = v.getPrice() / v.getHorsepower() - c.getPrice() / c.getHorsepower();
        if (judge < 0) {
            removeVehicle(c);
        } else {
            removeVehicle(v);
        }
    }

    // REQUIRES: a and b should both be contained in choiceList AND the string s has to be one of the field names,
    //           with the exactly same name AND their price, horsepower and amountCanCarry cannot be equal
    // MODIFIES: this
    // EFFECTS:  prioritize one of the preferences, the one that loses in the comparison in that criteria will be
    //           removed from the list
    public void prioritizePreference(Vehicle a, Vehicle b, String s) {
        if (s.equals("preferredPrice")) {
            if (a.getPrice() < b.getPrice()) {
                removeVehicle(b);
            } else {
                removeVehicle(a);
            }
        }
        if (s.equals("preferredHorsepower")) {
            if (a.getHorsepower() < b.getHorsepower()) {
                removeVehicle(a);
            } else {
                removeVehicle(b);
            }
        }
        if (s.equals("preferredSize")) {
            if (a.getAmountCanCarry() < b.getAmountCanCarry()) {
                removeVehicle(a);
            } else {
                if (a.getAmountCanCarry() > b.getAmountCanCarry()) {
                    removeVehicle(b);
                }
            }
        }
    }

    // EFFECTS: get the number of vehicles in the choiceSet
    public int length() {
        return choiceList.size();
    }

    // EFFECTS: return true if the list contains the element, otherwise false
    public boolean doesContain(Vehicle v) {
        boolean result = false;
        for (Vehicle e : choiceList) {
            if (e.getModelName() == v.getModelName()) {
                result = true;
                break;
            }
        }
        return result;
    }

    public String printEventLog(EventLog el) {
        String nextString = "";
        for (Event next : el) {
            nextString = nextString + next.toString() + "\n\n";
        }
        return nextString;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("choiceSet", choiceSetToJson());
        return json;
    }

    // EFFECTS: returns vehicles in this choiceSet as a JSON array
    public JSONArray choiceSetToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Vehicle v : choiceList) {
            jsonArray.put(v.toJson());
        }

        return jsonArray;
    }
}

