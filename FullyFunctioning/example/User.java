package com.example;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class User {
    private IntegerProperty userId;
    private StringProperty fName;
    private StringProperty lName;
    private IntegerProperty points;

    /* Add a constructor, and define getters and setters */

    public User(int userId, String fName, String lName, int points) {
        this.userId = new SimpleIntegerProperty(userId);
        this.fName = new SimpleStringProperty(fName);
        this.lName = new SimpleStringProperty(lName);
        this.points = new SimpleIntegerProperty(points);
    }

    // Getters
    public int getUserId() { return userId.get(); }
    public String getfName() { return fName.get(); }
    public String getlName() { return lName.get(); }
    public int getPoints() { return points.get(); }

    // Setters
    public void setUserId(int userId) { this.userId.set(userId); }
    public void setfName(String fName) { this.fName.set(fName); }
    public void setlName(String lName) { this.lName.set(lName); }
    public void setPoints(int points) { this.points.set(points); }

    // Property methods para TableView binding
    public IntegerProperty userIdProperty() { return userId; }
    public StringProperty fNameProperty() { return fName; }
    public StringProperty lNameProperty() { return lName; }
    public IntegerProperty pointsProperty() { return points; }

}
