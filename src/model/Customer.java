package model;

import service.HasId;

public class Customer implements HasId {
    private int id;
    private String fullName;
    private String phone;
    private String email;

    public Customer() { // для Jackson
    }

    public Customer(int id, String fullName, String phone, String email) {
        if (id < 0) throw new IllegalArgumentException("id не может быть отрицательным");
        if (fullName == null || fullName.trim().isEmpty())
            throw new IllegalArgumentException("fullName не может быть пустым");
        if (phone == null || phone.trim().isEmpty()) throw new IllegalArgumentException("phone не может быть пустым");
        if (email == null || email.trim().isEmpty()) throw new IllegalArgumentException("email не может быть пустым");
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return fullName + " (тел: " + phone + ")";
    }
}

