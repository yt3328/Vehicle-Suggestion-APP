package ui;

import model.Vehicle;

import javax.swing.*;
import java.awt.*;

/**
 * Represents the vehicle panel for user to enter potential vehicle information
 */
// based on KeyPad.java from AlarmSystem; link below
// <github.students.cs.ubc.ca/CPSC210/AlarmSystem/blob/main/src/main/ca/ubc/cpsc210/alarm/ui/KeyPad.java
public class VehicleInformationArea extends JPanel {
    private JTextField modelName;
    private JTextField brandName;
    private JTextField price;
    private JTextField size;
    private JTextField horsepower;
    private JTextField cylinderType;
    private static final int WIDTH = 300;
    private static final int HEIGHT = 250;

    // EFFECTS: constructor sets up a vehicle panel, where users can enter th information of vehicle they want to add,
    //          in the order of modelName, brandName, price, size, horsepower and cylinderType
    // @param parent the parent component
    public VehicleInformationArea(Component parent) {
        modelName = new JTextField(10);
        modelName.setEditable(true);
        add(modelName);

        brandName = new JTextField(10);
        brandName.setEditable(true);
        add(brandName);

        price = new JTextField(10);
        price.setEditable(true);
        add(price);

        size = new JTextField(10);
        size.setEditable(true);
        add(size);

        horsepower = new JTextField(10);
        horsepower.setEditable(true);
        add(horsepower);

        cylinderType = new JTextField(10);
        cylinderType.setEditable(true);
        add(cylinderType);

        setMinimumSize(new Dimension(WIDTH, HEIGHT));
        setSize(WIDTH, HEIGHT);
        setPosition(parent);
        setVisible(true);
    }

    // EFFECTS: sets the position of this panel in which choiceList with added vehicles printed relative to parent
    // @param parent the parent component
    private void setPosition(Component parent) {
        setLocation(400,300);
    }

    // MODIFIES: this
    // EFFECTS: gets the vehicle information from the choiceList panel
    public Vehicle getVehicle() {
        String model = modelName.getText();
        String brand = brandName.getText();
        int price1 = Integer.parseInt(price.getText());
        int size1 = Integer.parseInt(size.getText());
        int horsepower1 = Integer.parseInt(horsepower.getText());
        String cylinderType1 = cylinderType.getText();
        Vehicle vehicle1 = new Vehicle(model, brand, price1, size1, horsepower1, cylinderType1);
        return vehicle1;
    }


}
