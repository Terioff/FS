package model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Kreslo extends Furniture {
    private int legs;
    private boolean hasPodlocotniki;

    public Kreslo() {  // для Jackson
    }

    public Kreslo(String name, double price, Status status, int legs, boolean hasPodlocotniki) {
        super(name, "Кресло", price, status);
        this.legs = legs;
        this.hasPodlocotniki = hasPodlocotniki;
    }

    public int getLegs() {
        return legs;
    }

    public void setLegs(int legs) {
        this.legs = legs;
    }

    public boolean isHasPodlocotniki() {
        return hasPodlocotniki;
    }

    public void setHasPodlocotniki(boolean hasPodlocotniki) {
        this.hasPodlocotniki = hasPodlocotniki;
    }

    @JsonIgnore
    @Override
    public String getDescription() {
        return "";
    }

    @Override
    public String toString() {
        return getName() + " (" + getPrice() + " руб.)";
    }
}