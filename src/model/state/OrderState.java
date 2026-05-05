package model.state;

import model.Order;
import model.OrderStatus;

public interface OrderState {
    void changeStatus(Order order, OrderStatus newStatus);
}