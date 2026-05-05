package model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Shkaf extends Furniture {
    private int doors;
    private int shelves;

    public Shkaf() {  // для Jackson
    }

    public Shkaf(String name, double price, Status status, int doors, int shelves) {
        super(name, "Шкаф", price, status);
        this.doors = doors;
        this.shelves = shelves;
    }

    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }

    public int getShelves() {
        return shelves;
    }

    public void setShelves(int shelves) {
        this.shelves = shelves;
    }

    @JsonIgnore
    @Override
    public String getDescription() {
        return getName() + " - " + getCategory() + " (" + getPrice() + " руб., " + getStatus() + ")";
    }

    @Override
    public String toString() {
        return getName() + " (" + getPrice() + " руб.)";
    }
}