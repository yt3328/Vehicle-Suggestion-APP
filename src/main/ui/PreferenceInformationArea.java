package ui;

import model.Preference;

import javax.swing.*;
import java.awt.*;

/**
 * Represents the preference panel for user to enter preference information
 */
// based on KeyPad.java from AlarmSystem; link below
// <github.students.cs.ubc.ca/CPSC210/AlarmSystem/blob/main/src/main/ca/ubc/cpsc210/alarm/ui/KeyPad.java
public class PreferenceInformationArea extends JPanel {
    private JTextField preferredBrandName;
    private JTextField preferredPrice;
    private JTextField preferredSize;
    private JTextField preferredHorsepower;
    private JTextField preferredCylinderType;
    private static final int WIDTH = 300;
    private static final int HEIGHT = 250;

    // EFFECTS: constructor sets up a preference panel, where users can enter their preference information,
    //          in the order of preferredBrandName, preferredPrice, preferredSize, preferredHorsepower and
    //          preferredCylinderType
    // @param parent the parent component
    public PreferenceInformationArea(Component parent) {

        preferredBrandName = new JTextField(10);
        preferredBrandName.setEditable(true);
        add(preferredBrandName);

        preferredPrice = new JTextField(10);
        preferredPrice.setEditable(true);
        add(preferredPrice);

        preferredSize = new JTextField(10);
        preferredSize.setEditable(true);
        add(preferredSize);

        preferredHorsepower = new JTextField(10);
        preferredHorsepower.setEditable(true);
        add(preferredHorsepower);

        preferredCylinderType = new JTextField(10);
        preferredCylinderType.setEditable(true);
        add(preferredCylinderType);

        setMinimumSize(new Dimension(WIDTH, HEIGHT));
        setSize(WIDTH, HEIGHT);
        setPosition(parent);
        setVisible(true);
    }

    // EFFECTS: sets the position of this panel in which user's preference will be printed relative to parent
    // @param parent the parent component
    private void setPosition(Component parent) {
        setLocation(400,300);
    }

    // MODIFIES: this
    // EFFECTS: gets the user's preference from the preference panel
    public Preference getPreference() {
        String brand = preferredBrandName.getText();
        int price1 = Integer.parseInt(preferredPrice.getText());
        int size1 = Integer.parseInt(preferredSize.getText());
        int horsepower1 = Integer.parseInt(preferredHorsepower.getText());
        String cylinderType1 = preferredCylinderType.getText();
        Preference preference1 = new Preference(brand, price1, size1, horsepower1, cylinderType1);
        return preference1;
    }
}
