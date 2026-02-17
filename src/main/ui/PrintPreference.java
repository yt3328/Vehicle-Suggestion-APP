package ui;

import model.ChoiceSet;
import model.Preference;

import javax.swing.*;
import java.awt.*;

/**
 * Represents the preference panel for printing the user's preference to the ChoiceSetPanel
 */
// based on ScreenPrinter.java from AlarmSystem; link below
// <github.students.cs.ubc.ca/CPSC210/AlarmSystem/blob/main/src/main/ca/ubc/cpsc210/alarm/ui/ScreenPrinter.java
public class PrintPreference extends JInternalFrame {
    private JTextArea preferenceArea;
    private static final int WIDTH = 300;
    private static final int HEIGHT = 300;

    // EFFECTS: constructor sets up a preference panel, which user's preference will be printed on screen
    // @param parent the parent component
    public PrintPreference(Component parent) {
        super("User's Preference", false, true, false, true);
        preferenceArea = new JTextArea();
        preferenceArea.setEditable(false);
        add(preferenceArea);
        setMinimumSize(new Dimension(WIDTH, HEIGHT));
        setSize(WIDTH, HEIGHT);
        setPosition(parent);
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: print the preference that user entered to the preference internalFrame
    public void printPreference(Preference preference) {
        preferenceArea.setText("PreferredBrandName: " + preference.getPreferredBrand() + "\n"
                + "PreferredPrice: " + preference.getPreferredPrice() + "\n"
                + "PreferredSize: " + preference.getPreferredSize() + "\n"
                + "PreferredHorsePower: " + preference.getPreferredHorsepower() + "\n"
                + "PreferredCylinderType: " + preference.getPreferredCylinder() + "\n\n");
    }

    // EFFECTS: sets the position of this panel in which user's preference will be printed relative to parent
    // @param parent the parent component
    private void setPosition(Component parent) {
        setLocation(parent.getWidth() - getWidth() - 20,
                parent.getHeight() - getHeight() - 20);
    }
}
