package dataStorage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import model.Customer;
import model.Furniture;
import model.Order;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class DataStorage {
    private List<Customer> customers;
    private List<Furniture> furniture;
    private List<Order> orders;

    public DataStorage() { // для Jackson
    }

    public DataStorage(List<Customer> customers, List<Furniture> furniture, List<Order> orders) {
        this.customers = customers;
        this.furniture = furniture;
        this.orders = orders;
    }

    public static DataStorage loadFromFile(String fileName) throws IOException {
        ObjectMapper mapper = createObjectMapper();
        return mapper.readValue(new File(fileName), DataStorage.class);
    }

    private static ObjectMapper createObjectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        return mapper;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public List<Furniture> getFurniture() {
        return furniture;
    }

    public void setFurniture(List<Furniture> furniture) {
        this.furniture = furniture;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void saveToFile(String fileName) throws IOException {
        ObjectMapper mapper = createObjectMapper();
        mapper.writeValue(new File(fileName), this);
    }
}