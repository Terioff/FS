package model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Table extends Furniture {
    private String topShape;

    public Table() {  // для Jackson
    }

    public Table(String name, double price, Status status, String topShape) {
        super(name, "Стол", price, status);
        this.topShape = topShape;
    }

    public String getTopShape() {
        return topShape;
    }

    public void setTopShape(String topShape) {
        this.topShape = topShape;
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