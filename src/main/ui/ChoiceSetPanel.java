package ui;

import model.ChoiceSet;
import model.Preference;
import model.Vehicle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Sets up a panel, which is contained in the main GUI window, this present the choiceList and user's preference,
// in addition two buttons which display user's preference and add vehicle to the list
// based on AlarmControllerUI.java from AlarmSystem; link below
// <github.students.cs.ubc.ca/CPSC210/AlarmSystem/blob/main/src/main/ca/ubc/cpsc210/alarm/ui/AlarmControllerUI.java
public class ChoiceSetPanel extends JPanel {
    protected ChoiceSet choiceSet;
    protected PrintChoiceSet printChoiceSet;
    protected PrintPreference printPreference;
    private VehicleInformationArea vehicleInfo;
    private PreferenceInformationArea preferenceInfo;
    private static final int WIDTH = 600;
    private static final int HEIGHT = 400;
    protected Preference preference;

    // Constructs the panel
    // EFFECTS: sets up the panel, with choiceList and user's preference, and two functions
    //          which users can display preference and add vehicles to the choiceList
    public ChoiceSetPanel() {
        setUpHelp();

        setUpPanel();

        JButton button = new JButton("Add Vehicle");
        button.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent arg0) {
                Vehicle vehicle = vehicleInfo.getVehicle();
                if (choiceSet.addVehicle(vehicle, preference)) {
                    choiceSet.add(vehicle);
                    printChoiceSet.printChoiceSet(vehicle);
                }
            }
        });
        add(button, BorderLayout.SOUTH);

        preferenceInfo = new PreferenceInformationArea(ChoiceSetPanel.this);
        add(preferenceInfo, BorderLayout.SOUTH);

        addDisplayPreferenceButton();
    }

    // MODIFIES: this, panel
    // EFFECTS: conduct basic set up of the panel, including size, color, label name
    public void setUpHelp() {
        setMaximumSize(new Dimension(WIDTH, HEIGHT));
        setPreferredSize(new Dimension(WIDTH,HEIGHT));
        setBackground(Color.LIGHT_GRAY);
        this.choiceSet = new ChoiceSet();
        final JLabel label = new JLabel("Choice List");
        add(label, BorderLayout.NORTH);
        preference = null;
    }

    // MODIFIES: this, panel
    // EFFECTS: add the choiceList, user's preference and add vehicle function to the panel
    public void setUpPanel() {
        printChoiceSet = new PrintChoiceSet(ChoiceSetPanel.this);
        add(printChoiceSet);

        printPreference = new PrintPreference(ChoiceSetPanel.this);
        add(printPreference);

        vehicleInfo = new VehicleInformationArea(ChoiceSetPanel.this);
        add(vehicleInfo, BorderLayout.SOUTH);
    }

    // MODIFIES: this, panel
    // EFFECTS: add the add preference function to the panel, which is encapsulated by a button
    public void addDisplayPreferenceButton() {
        JButton button2 = new JButton("Display user's preference");
        button2.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent evt) {
                preference = preferenceInfo.getPreference();
                printPreference.printPreference(preference);
                preference.preferenceHelper(preference);
            }
        });
        add(button2, BorderLayout.SOUTH);
    }
}
