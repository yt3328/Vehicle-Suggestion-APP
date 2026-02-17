package ui;

import model.ChoiceSet;
import model.Preference;
import model.Vehicle;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

// Car Suggestion application
// based on Teller app; link below
// <github.students.cs.ubc.ca/CPSC210/TellerApp/blob/main/src/main/ca/ubc/cpsc210/bank/ui/TellerApp.java>
public class CarSuggestionApp {
    private static final String JSON_STORE = "./data/choiceSet.json";
    protected ChoiceSet choices;
    private Scanner input;
    private Vehicle vehicle1;
    private Preference preference1;
    private Vehicle compare1;
    private Vehicle compare2;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: runs the Car Suggestion application
    public CarSuggestionApp() throws FileNotFoundException {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runCarSuggestion();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runCarSuggestion() {
        boolean keepRunning = true;
        String command = null;

        initiate();

        while (keepRunning) {
            displayMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("end")) {
                keepRunning = false;
            } else {
                processUserCommand(command);
            }
        }

        System.out.println("\nThank You For Using the App!");
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processUserCommand(String command) {
        if (command.equals("set")) {
            doSetPreference();
        } else if (command.equals("add")) {
            doAddVehicle();
        } else if (command.equals("remove")) {
            doRemoveVehicle();
        } else if (command.equals("compare")) {
            doCompare();
        } else if (command.equals("modify")) {
            doModify();
        } else if (command.equals("prioritize")) {
            doPrioritize();
        } else if (command.equals("save")) {
            saveChoiceSet();
        } else if (command.equals("load")) {
            loadChoiceSet();
        } else {
            System.out.println("function cannot be found");
        }
    }

    // MODIFIES: this
    // EFFECTS: initiates ChoiceSet
    private void initiate() {
        choices = new ChoiceSet();
        input = new Scanner(System.in);
        input.useDelimiter("\n");
    }

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\nChoose from:");
        System.out.println("\ts -> set");
        System.out.println("\ta -> add");
        System.out.println("\tr -> remove");
        System.out.println("\tc -> compare");
        System.out.println("\tm -> modify");
        System.out.println("\tp -> prioritize");
        System.out.println("\tsave -> saveChoiceSet");
        System.out.println("\tl -> loadChoiceSet");
        System.out.println("\te -> end");
    }

    // MODIFIES: this
    // EFFECTS: create a user preference
    private void doSetPreference() {
        System.out.print("Create Your preference, declare your preferred brand, preferred price, preferred size"
                + "preferred horsepower and preferred cylinderType of vehicle");
        String preferredBrand = input.next();
        int preferredPrice = input.nextInt();
        int preferredSize = input.nextInt();
        int preferredHorsePower = input.nextInt();
        String preferredCylinderType = input.next();
        this.preference1 = new Preference(preferredBrand, preferredPrice, preferredSize, preferredHorsePower,
                preferredCylinderType);
    }

    // MODIFIES: this
    // EFFECTS: user create a vehicle add it to the list if it meets the user's particular requirement
    public void doAddVehicle() {
        System.out.print("Create a vehicle, enter its model name, brand name, price, size, HP and cylinderType");
        String modelName = input.next();
        String brandName = input.next();
        int price = input.nextInt();
        int amountCanCarry = input.nextInt();
        int horsePower = input.nextInt();
        String cylinderType = input.next();
        vehicle1 = new Vehicle(modelName, brandName, price, amountCanCarry, horsePower, cylinderType);

        if (choices.addVehicle(vehicle1, preference1) == true) {
            choices.add(vehicle1);
            System.out.print(vehicle1.getModelName() + " is added successfully");
        } else {
            System.out.print(vehicle1.getModelName() + " cannot be added to your choices");
        }
    }

    // REQUIRES: the vehicle that you entered must be contained in the list
    // MODIFIES: this
    // EFFECTS:  enter the information of a vehicle that you want to remove and remove it from the list
    private void doRemoveVehicle() {
        System.out.print("Which Vehicle do you want to remove? Enter the model name of it");
        String modelName = input.next();
        boolean succeed = false;
        for (Vehicle e : choices) {
            if (e.getModelName().equals(modelName)) {
                choices.removeVehicle(e);
                succeed = true;
            }
        }
        if (succeed == true) {
            System.out.print(modelName + " is successfully removed");
        } else {
            System.out.print("The vehicle that you entered cannot be found");
        }
    }

    // REQUIRES: model name that is entered must belong to a vehicle that already exists in the list
    // MODIFIES: this
    // EFFECTS: compare between two vehicles, and remove the one that loses the comparison
    private void doCompare() {
        System.out.print("Enter two model names of two vehicles that already exists in the list");
        String modelName = input.next();
        String modelName2 = input.next();
        for (Vehicle e : choices) {
            if (e.getModelName().equals(modelName)) {
                this.compare1 = e;
            } else if (e.getModelName().equals(modelName2)) {
                this.compare2 = e;
            } else {
                System.out.print("at least one of the vehicles that you entered does not exist");
            }
        }

        choices.compareVehicles(compare1, compare2);
        if (choices.doesContain(compare1)) {
            System.out.print(compare1.getModelName() + " wins the comparison the second vehicle is dropped");
        } else {
            System.out.print(compare2.getModelName() + " wins the comparison the first vehicle is dropped");
        }
    }

    // MODIFIES: this
    // EFFECTS; modifies the preference
    private void doModify() {
        System.out.print("Enter your new preference");
        String newPreferredBrand = input.next();
        int newPreferredPrice = input.nextInt();
        int newPreferredSize = input.nextInt();
        int newPreferredHorsepower = input.nextInt();
        String newPreferredCylinderType = input.next();
        preference1 = new Preference(newPreferredBrand, newPreferredPrice, newPreferredSize, newPreferredHorsepower,
                newPreferredCylinderType);
    }

    // REQUIRES: the two vehicles that you entered must be contained in choices
    // MODIFIES: this
    // EFFECTS:  user enters the criteria to prioritize, then add the information for the two vehicles to
    //           perform comparison, the one that loses will be dropped from the list
    private void doPrioritize() {
        System.out.print("Which criteria do you want to prioritize");
        String prioritizeItem = input.next();

        System.out.print("Enter two model names of two vehicles that already exists in the list");
        String modelName = input.next();
        String modelName2 = input.next();
        for (Vehicle e : choices) {
            if (e.getModelName().equals(modelName)) {
                this.compare1 = e;
            } else if (e.getModelName().equals(modelName2)) {
                this.compare2 = e;
            } else {
                System.out.print("at least one of the vehicles that you entered does not exist");
            }
        }

        choices.prioritizePreference(compare1, compare2, prioritizeItem);
        if (choices.doesContain(compare1)) {
            System.out.print(compare1.getModelName() + " wins the comparison the second vehicle is dropped");
        } else {
            System.out.print(compare2.getModelName() + " wins the comparison the first vehicle is dropped");
        }
    }

    // EFFECTS: saves the choiceSet to file
    private void saveChoiceSet() {
        try {
            jsonWriter.open();
            jsonWriter.writeBoth(choices, preference1);
            jsonWriter.close();
            System.out.println("Saved the choiceSet to" + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads choiceSet from file
    private void loadChoiceSet() {
        try {
            choices = jsonReader.read();
            preference1 = jsonReader.readPref();
            System.out.println("Loaded the choiceSet from JSON_STORE");
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}


