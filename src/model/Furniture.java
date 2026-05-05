package model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import service.HasId;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Divan.class, name = "divan"),
        @JsonSubTypes.Type(value = Table.class, name = "table"),
        @JsonSubTypes.Type(value = Shkaf.class, name = "shkaf"),
        @JsonSubTypes.Type(value = Kreslo.class, name = "kreslo"),
        @JsonSubTypes.Type(value = OtherFurniture.class, name = "other")
})
public abstract class Furniture implements HasId {
    private int id;
    private String name;
    private String category;
    private double price;
    private Status status;

    public Furniture() { // для Jackson
    }

    public Furniture(String name, String category, double price, Status status) {
        if (price < 0) throw new IllegalArgumentException("price не может быть отрицательным");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("name не может быть пустым");
        if (category == null || category.trim().isEmpty())
            throw new IllegalArgumentException("category не может быть пустым");
        if (status == null) throw new IllegalArgumentException("status не может быть null");
        this.name = name;
        this.category = category;
        this.price = price;
        this.status = status;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public abstract String getDescription();

}
