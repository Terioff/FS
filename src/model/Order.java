package model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import model.state.OrderState;
import model.state.OrderStateFactory;
import service.HasId;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class Order implements HasId {
    private int id;
    private Customer customer;
    private List<OrderItem> orderItems;
    private OrderStatus orderStatus;
    @JsonIgnore
    private OrderState state;
    private LocalDateTime dateCreatedOrder;
    private LocalDateTime latestDataChangesOrder;

    public Order() { // для Jackson
    }

    public Order(int id, Customer customer, List<OrderItem> orderItems, OrderStatus orderStatus,
                 LocalDateTime dateCreatedOrder, LocalDateTime latestDataChangesOrder) {
        if (id < 0) {
            throw new IllegalArgumentException("id не может быть отрицательным");
        }
        if (customer == null) {
            throw new IllegalArgumentException("customer не может быть null");
        }
        if (orderItems == null) {
            throw new IllegalArgumentException("orderItems не может быть null");
        }
        if (orderStatus == null) {
            throw new IllegalArgumentException("orderStatus не может быть null");
        }
        if (dateCreatedOrder == null) {
            throw new IllegalArgumentException("dateCreatedOrder не может быть null");
        }
        if (latestDataChangesOrder == null) {
            latestDataChangesOrder = dateCreatedOrder;
        }

        this.id = id;
        this.customer = customer;
        this.orderItems = orderItems;
        this.orderStatus = orderStatus;
        this.state = new OrderStateFactory().createState(orderStatus);
        this.dateCreatedOrder = dateCreatedOrder;
        this.latestDataChangesOrder = latestDataChangesOrder;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
        this.state = new OrderStateFactory().createState(orderStatus);
    }

    public LocalDateTime getDateCreatedOrder() {
        return dateCreatedOrder;
    }

    public LocalDateTime getLatestDataChangesOrder() {
        return latestDataChangesOrder;
    }

    public void setLatestDataChangesOrder(LocalDateTime latestDataChangesOrder) {
        this.latestDataChangesOrder = latestDataChangesOrder;
    }

    @JsonIgnore
    public double getTotalPrice() {
        double total = 0;
        for (OrderItem item : orderItems) {
            total = total + item.getTotalPrice();
        }
        return total;
    }

    public void setStatus(OrderStatus status) {
        if (state == null) {
            state = new OrderStateFactory().createState(orderStatus);
        }
        state.changeStatus(this, status);
    }

    public void setOrderStatusFromState(OrderStatus status) {
        orderStatus = status;
        state = new OrderStateFactory().createState(status);
        latestDataChangesOrder = LocalDateTime.now();
    }


    @JsonIgnore
    public String getFormattedItems() {
        if (orderItems == null || orderItems.isEmpty()) {
            return "";
        }
        return orderItems.stream()
                .map(item -> item.getFurniture().getName() + " x" + item.getCount())
                .collect(Collectors.joining("\n"));
    }


    @Override
    public String toString() {
        return "Заказ №" + id + " от " + dateCreatedOrder.toLocalDate() + ", клиент: " + customer.getFullName()
                + ", сумма: " + getTotalPrice() + " руб., статус: " + orderStatus;
    }
}