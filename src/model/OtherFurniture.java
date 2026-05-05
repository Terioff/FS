package model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class OtherFurniture extends Furniture {
    private String additionalInfo;

    public OtherFurniture() {  // для Jackson
    }

    public OtherFurniture(String name, String category, double price, Status status, String additionalInfo) {
        super(name, category, price, status);
        this.additionalInfo = additionalInfo;
    }

    public String getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(String additionalInfo) {
        this.additionalInfo = additionalInfo;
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