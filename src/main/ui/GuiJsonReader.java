package ui;

import persistence.JsonReader;

import java.io.IOException;

// based on JsonSerializationDemo; link below
// <github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo>
// Represents a reader that reads choiceSet from JSON data stored in file
public class GuiJsonReader extends JsonReader {

    // calls the superClass's constructor
    public GuiJsonReader(String sourceFile) {
        super(sourceFile);
    }
}
