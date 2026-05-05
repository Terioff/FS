package model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Divan extends Furniture {
    private String transformationMechanism;

    public Divan() { // для Jackson
    }

    public Divan(String name, double price, Status status, String transformationMechanism) {
        super(name, "Диван", price, status);
        this.transformationMechanism = transformationMechanism;
    }

    public String getTransformationMechanism() {
        return transformationMechanism;
    }

    public void setTransformationMechanism(String transformationMechanism) {
        this.transformationMechanism = transformationMechanism;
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