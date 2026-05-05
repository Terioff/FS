package facade;

import dataStorage.DataStorage;
import model.Customer;
import model.Furniture;
import model.Order;
import service.CustomerService;
import service.FurnitureService;
import service.OrderService;

import java.io.IOException;
import java.util.List;

public class FurnitureSalonFacade {
    private CustomerService customerService;
    private FurnitureService furnitureService;
    private OrderService orderService;

    public FurnitureSalonFacade() {
        customerService = new CustomerService();
        furnitureService = new FurnitureService();
        orderService = new OrderService();

        customerService.setOrderService(orderService);
        furnitureService.setOrderService(orderService);
    }

    public void saveToFile(String path) throws IOException {
        DataStorage storage = new DataStorage(
                customerService.getAll(),
                furnitureService.getAll(),
                orderService.getAll()
        );
        storage.saveToFile(path);
    }

    public void loadFromFile(String path) throws IOException {
        DataStorage storage = DataStorage.loadFromFile(path);
        customerService.setItems(storage.getCustomers());
        furnitureService.setItems(storage.getFurniture());
        orderService.setItems(storage.getOrders());
    }

    public CustomerService getCustomerService() {
        return customerService;
    }

    public FurnitureService getFurnitureService() {
        return furnitureService;
    }

    public OrderService getOrderService() {
        return orderService;
    }

    public List<Customer> getCustomers() {
        return customerService.getAll();
    }

    public List<Furniture> getFurniture() {
        return furnitureService.getAll();
    }

    public List<Order> getOrders() {
        return orderService.getAll();
    }
}