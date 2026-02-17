package ui;

import model.ChoiceSet;
import model.EventLog;
import model.Preference;
import model.Vehicle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Represents Car Suggestion APP's main window frame (GUI);
 */
// based on SpaceInvaders.java from SpacedInvadersBase; link below
// <github.students.cs.ubc.ca/CPSC210/B02-SpaceInvadersBase
// /blob/main/src/main/ca/ubc/cpsc210/spaceinvaders/ui/SpaceInvaders.java>
public class CarSuggestionGUI extends JFrame {
    private ChoiceSetPanel choiceSetPanel;
    private static final int WIDTH = 1000;
    private static final int HEIGHT = 800;
    private ImageIcon coverImage;
    private JLabel displayField;
    private JMenuBar menuBar;
    private JMenu fileMenu;
    private GuiJsonWriter guiJsonWriter;
    private static final String JSON_STORE = "./data/GUIChoiceSet.json";
    protected ChoiceSet choicesLoad;
    private Preference preferenceLoad;
    private GuiJsonReader guiJsonReader;

    // Constructs main window
    // EFFECTS: sets up the main window in which a panel with preference, choiceLists will be presented,
    // with the option to save and load, in addition to a cover image and functions to add vehicles to the
    // choiceLists
    public CarSuggestionGUI() throws FileNotFoundException {
        JFrame frame = new JFrame("Car Suggestion App");
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setMinimumSize(new Dimension(WIDTH, HEIGHT));

        guiJsonWriter = new GuiJsonWriter(JSON_STORE);
        guiJsonReader = new GuiJsonReader(JSON_STORE);
        choicesLoad = new ChoiceSet();

        addMenu(frame);

        frame.add(choiceSetPanel, BorderLayout.NORTH);

        coverImage = new ImageIcon(getClass().getResource("cover.jpg"));
        displayField = new JLabel(coverImage);
        frame.add(displayField, BorderLayout.SOUTH);

        frame.addWindowListener(new java.awt.event.WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {
                System.out.println(choicesLoad.printEventLog(EventLog.getInstance()));
                System.exit(0);
            }
        });

        frame.pack();
        frame.setVisible(true);
    }

    // Set up the menu with save and load functions
    // MODIFIES: this, frame
    // EFFECTS: sets up a menu at the very top of the frame, including menuBar, which contains
    //          a file menu, and the file menu contains two menuItems, which one provides the
    //          function of saving, and one provides the function of loading
    public void addMenu(JFrame frame) {
        choiceSetPanel = new ChoiceSetPanel();
        menuBar = new JMenuBar();
        fileMenu = new JMenu("File");
        menuBar.add(fileMenu);

        JMenuItem saveItem = new JMenuItem(new SaveAction());
        saveItem.setMnemonic('S');
        saveItem.setAccelerator(KeyStroke.getKeyStroke("Control S"));
        fileMenu.add(saveItem);

        JMenuItem loadItem = new JMenuItem(new LoadAction());
        loadItem.setMnemonic('L');
        loadItem.setAccelerator(KeyStroke.getKeyStroke("Control L"));
        fileMenu.add(loadItem);

        JMenuItem exitItem = new JMenuItem(new ExitAction());
        exitItem.setMnemonic('E');
        exitItem.setAccelerator(KeyStroke.getKeyStroke("Control E"));
        fileMenu.add(exitItem);

        frame.setJMenuBar(menuBar);
    }

    /**
     * Represents the action to be taken when the user wants to save the information
     */
    private class SaveAction extends AbstractAction {

        SaveAction() {
            super("Save");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                guiJsonWriter.open();
                guiJsonWriter.writeBoth(choiceSetPanel.choiceSet, choiceSetPanel.preference);
                guiJsonWriter.close();
                System.out.println("Saved the choiceSet to" + JSON_STORE);
            } catch (FileNotFoundException e1) {
                System.out.println("Unable to write to file: " + JSON_STORE);
            }
        }
    }

    /**
     * Represents the action to be taken when the user wants to load the previously saved data
     */
    private class LoadAction extends AbstractAction {

        LoadAction() {
            super("Load");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                choicesLoad = guiJsonReader.read();
                preferenceLoad = guiJsonReader.readPref();

                for (Vehicle v : choicesLoad) {
                    choiceSetPanel.choiceSet.add(v);
                }

                for (Vehicle v : choiceSetPanel.choiceSet) {
                    choiceSetPanel.printChoiceSet.printChoiceSet(v);
                }

                choiceSetPanel.printPreference.printPreference(preferenceLoad);
                choiceSetPanel.preference = preferenceLoad;
                System.out.println("Loaded the choiceSet from " + JSON_STORE);
            } catch (IOException e1) {
                System.out.println("Unable to read from file: " + JSON_STORE);
            }
        }
    }

    /**
     * Represents the action to be taken when the user wants to exit the program
     */
    private class ExitAction extends AbstractAction {

        ExitAction() {
            super("Exit");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println(choicesLoad.printEventLog(EventLog.getInstance()));
            System.exit(0);
        }
    }
}

