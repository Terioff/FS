package model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class OrderItem {
    private Furniture furniture;
    private int count;
    private double priceInMomentOrder;

    public OrderItem() { // для Jackson
    }

    public OrderItem(Furniture furniture, int count, double priceInMomentOrder) {
        if (furniture == null) {
            throw new IllegalArgumentException("furniture не может быть null");
        }
        if (count <= 0) {
            throw new IllegalArgumentException("count должен быть положительным (больше нуля)");
        }
        if (priceInMomentOrder <= 0) {
            throw new IllegalArgumentException("priceInMomentOrder должна быть положительной");
        }
        this.furniture = furniture;
        this.count = count;
        this.priceInMomentOrder = priceInMomentOrder;
    }

    public Furniture getFurniture() {
        return furniture;
    }

    public void setFurniture(Furniture furniture) {
        this.furniture = furniture;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public double getPriceInMomentOrder() {
        return priceInMomentOrder;
    }

    public void setPriceInMomentOrder(double priceInMomentOrder) {
        this.priceInMomentOrder = priceInMomentOrder;
    }



    @JsonIgnore
    public double getTotalPrice() {
        return priceInMomentOrder * count;
    }

    @Override
    public String toString() {
        return furniture.getName() + " x" + count + " = " + getTotalPrice() + " руб.";
    }


}
