package ui;

import model.ChoiceSet;
import model.Vehicle;

import javax.swing.*;
import java.awt.*;

/**
 * Represents the ChoiceSet panel for printing the choiceList with the added vehicles to the ChoiceSetPanel
 */
// based on ScreenPrinter.java from AlarmSystem; link below
// <github.students.cs.ubc.ca/CPSC210/AlarmSystem/blob/main/src/main/ca/ubc/cpsc210/alarm/ui/ScreenPrinter.java
public class PrintChoiceSet extends JInternalFrame {
    private JTextArea choiceListArea;
    private static final int WIDTH = 300;
    private static final int HEIGHT = 300;

    // EFFECTS: constructor sets up a choiceList panel, which choiceList with the add vehicles printed on screen
    // @param parent the parent component
    public PrintChoiceSet(Component parent) {
        super("Choice List", false, true, false, true);
        choiceListArea = new JTextArea();
        choiceListArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(choiceListArea);
        add(scrollPane);
        setMinimumSize(new Dimension(WIDTH, HEIGHT));
        setSize(WIDTH,HEIGHT);
        setPosition(parent);
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: print the choiceSet that user entered to the PrintChoiceSet internalFrame
    public void printChoiceSet(Vehicle v) {
        choiceListArea.setText(choiceListArea.getText() + "ModelName: " + v.getModelName() + "\n"
                + "BrandName: " + v.getBrandName() + "\n"
                + "Price: " + v.getPrice() + "\n"
                + "Amount of People Can Carry: " + v.getAmountCanCarry() + "\n"
                + "Horsepower: " + v.getHorsepower() + "\n"
                + "CylinderType: " + v.getCylinderType() + "\n\n");
    }

    // EFFECTS: sets the position of this panel in which choiceList with added vehicles printed relative to parent
    // @param parent the parent component
    private void setPosition(Component parent) {
        setLocation(parent.getWidth() - getWidth() - 20,
                parent.getHeight() - getHeight() - 20);
    }
}
